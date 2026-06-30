---
name: Deploy-TesteUBots
description: >
  Deploy TesteUBots (ubots.monteirotech.com.br) to VPS using Docker Compose with
  Java Spring Boot backend with embedded SQLite, React frontend and Nginx.
  Use when user says "/deploy-ubots", "deploy testeubots", "subir ubots", or "deploy atendimentos".
---

## Goal

Deploy TesteUBots to production VPS:

1. Docker Compose with H2/SQLite + Java Spring Boot + Nginx (2 containers)
2. Isolated Docker network (testeubots-net)
3. Nginx serves static frontend and proxies to backend
4. Domain: ubots.monteirotech.com.br
5. Port 8090 on host (internal to container port 80)
6. Zero-downtime restart
7. SQLite database is persisted via Docker volume (testeubots-data)

## Architecture

```
┌──────────────────────────────────────────────┐
│  Docker Compose (testeubots)                  │
│  ┌────────────────────────────────────────┐  │
│  │  Nginx (:80) → host :8090              │  │
│  │  ├── Static files (React build)        │  │
│  │  ├── Proxy /api → backend:8080         │  │
│  │  └── Proxy /ws → backend:8080 (WS)     │  │
│  └────────────────────────────────────────┘  │
│  ┌────────────────────────────────────────┐  │
│  │  Java Spring Boot Backend (:8080)      │  │
│  │  └── REST API + WebSocket              │  │
│  └────────────────────────────────────────┘  │
│  ┌────────────────────────────────────────┐  │
│  │  H2/SQLite          │  │
│  │  └── Ephemeral (no volume mount)       │  │
│  └────────────────────────────────────────┘  │
│  Network: testeubots-net (isolated)          │
└──────────────────────────────────────────────┘
```

## VPS Configuration

- **Host**: <VPS_HOST> (same VPS as EditorMaster, SyncShort, MyPersonFinance)
- **User**: <VPS_USER>
- **SSH Key**: <SSH_KEY_PATH>
- **App dir**: /home/<VPS_USER>/apps/testeubots
- **Domain**: ubots.monteirotech.com.br
- **Port**: 8090 (host) → 80 (container)
- **Network**: testeubots-net (isolated)

## Workflow

### Phase 0 - Preflight

Run from repository root:

```bash
git status --porcelain
```

If there are uncommitted changes, auto-commit:

```bash
git add -u
git add . 2>/dev/null || true
git diff --cached --name-only | grep -E '\.(env|pem|key)$' || true
# If secrets found, unstage them:
# git restore --staged <file>

git commit -m "deploy: snapshot before production deploy" 2>/dev/null || true

DEPLOY_BRANCH=$(git show-ref --verify --quiet refs/heads/master && echo master || echo main)
git checkout "$DEPLOY_BRANCH"
git pull --ff-only origin "$DEPLOY_BRANCH" 2>/dev/null || true
```

### Phase 1 - Push to GitHub

```bash
DEPLOY_SHA=$(git rev-parse HEAD)
echo "$DEPLOY_SHA"
git push origin "$DEPLOY_BRANCH"
```

### Phase 2 - Pre-deploy safety check on VPS

**CRITICAL**: Verify we won't affect other apps:

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  echo '=== Running containers ==='
  docker ps --format 'table {{.Names}}\t{{.Status}}\t{{.Ports}}'
  echo '=== Port 8090 check ==='
  netstat -tlnp 2>/dev/null | grep ':8090' || echo 'Port 8090 available'
  echo '=== Disk space ==='
  df -h /home
  echo '=== Nginx sites ==='
  ls /etc/nginx/sites-enabled/ 2>/dev/null || echo 'no sites-enabled dir'
"
```

If port 8090 is in use by another service, STOP and alert user.

### Phase 3 - Sync code to VPS

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  mkdir -p /home/<VPS_USER>/apps/testeubots
"

rsync -az --delete \
  --exclude '.git' \
  --exclude 'node_modules' \
  --exclude 'frontend/node_modules' \
  --exclude 'frontend/dist' \
  --exclude 'backend/target' \
  --exclude '.env' \
  --exclude 'docs/screenshots' \
  ./ <VPS_USER>@<VPS_HOST>:/home/<VPS_USER>/apps/testeubots/
```

### Phase 4 - Build and run containers

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  cd /home/<VPS_USER>/apps/testeubots &&

  # Stop old containers (only ours, never others)
  docker-compose -f docker-compose.prod.yml down 2>/dev/null || true

  # Build and start
  docker-compose -f docker-compose.prod.yml up -d --build

  # Wait for startup
  echo 'Waiting for containers to start...'
  sleep 40

  # Check status
  docker-compose -f docker-compose.prod.yml ps
"
```

### Phase 5 - Configure Nginx reverse proxy

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  echo '<ROOT_PASSWORD>' | sudo -S tee /etc/nginx/sites-available/ubots.monteirotech.com.br > /dev/null << 'NGINXEOF'
server {
    listen 80;
    server_name ubots.monteirotech.com.br;

    location / {
        proxy_pass http://localhost:8090;
        proxy_http_version 1.1;
        proxy_set_header Upgrade \$http_upgrade;
        proxy_set_header Connection 'upgrade';
        proxy_set_header Host \$host;
        proxy_set_header X-Real-IP \$remote_addr;
        proxy_set_header X-Forwarded-For \$proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto \$scheme;
        proxy_cache_bypass \$http_upgrade;
    }
}
NGINXEOF

  # Enable site
  echo '<ROOT_PASSWORD>' | sudo -S ln -sf /etc/nginx/sites-available/ubots.monteirotech.com.br /etc/nginx/sites-enabled/ubots.monteirotech.com.br

  # Test and reload (only if all configs pass)
  echo '<ROOT_PASSWORD>' | sudo -S nginx -t && echo '<ROOT_PASSWORD>' | sudo -S systemctl reload nginx
"
```

### Phase 6 - Validate deployment

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  docker-compose -f docker-compose.prod.yml ps
  docker-compose -f docker-compose.prod.yml logs backend --tail 20
"

# Test from outside
curl -sS -o /dev/null -w '%{http_code}' http://ubots.monteirotech.com.br/
curl -sS -o /dev/null -w '%{http_code}' http://ubots.monteirotech.com.br/api/dashboard
```

Expected: Both return 200.

### Phase 7 - Post-deploy cleanup

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  docker builder prune -af --keep-storage=1GB --filter 'until=24h' || true
  docker image prune -af --filter 'until=24h' || true
"
```

## CRITICAL SAFETY RULES (NON-NEGOTIABLE)

### 1. NEVER Touch Other Containers

- Only stop/remove containers with name prefix `testeubots`
- NEVER run `docker stop $(docker ps -q)` or `docker rm $(docker ps -aq)`
- NEVER run `docker system prune -af` or `docker volume prune`
- ALWAYS use `docker-compose -f docker-compose.prod.yml` for compose commands

### 2. NEVER Modify Other Nginx Configs

- Only create/modify `/etc/nginx/sites-available/ubots.monteirotech.com.br`
- NEVER edit configs for other domains
- ALWAYS run `nginx -t` before reload
- If nginx test fails, STOP and investigate

### 3. Port Isolation

- Port 8090 only (mapped to container 80)
- NEVER bind to ports used by other services (80, 443, 3457, 3003, 5174, 5433)

### 4. Network Isolation

- Network: `testeubots-net` (own network, isolated)
- NEVER use `docker network prune`
- NEVER modify the default bridge or other projects' networks

### 5. Pre-Deploy Safety Checklist

Before executing ANY command on VPS:

```bash
# 1. Check running containers
ssh ... "docker ps --format 'table {{.Names}}\t{{.Status}}\t{{.Ports}}'"

# 2. Check port availability
ssh ... "netstat -tlnp 2>/dev/null | grep ':8090' || echo 'Port 8090 available'"

# 3. Check disk space
ssh ... "df -h /home"

# 4. Check existing nginx configs
ssh ... "ls /etc/nginx/sites-enabled/"
```

### User Approval Required

If ANY of these conditions are detected, PAUSE deploy and ask user:

1. Port 8090 is already in use by another service
2. Existing containers would be affected by our commands
3. Nginx config test fails for existing sites
4. Disk space is below 1GB

## Quick Deploy Command

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  cd /home/<VPS_USER>/apps/testeubots &&
  docker-compose -f docker-compose.prod.yml down &&
  docker-compose -f docker-compose.prod.yml up -d --build
"
```

## Troubleshooting

### Container won't start

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "
  cd /home/<VPS_USER>/apps/testeubots &&
  docker-compose -f docker-compose.prod.yml logs --tail 50
"
```

### Backend can't connect to H2/SQLite

SQLite e embedded no container do backend. Se houver erro de DB, verifique se o volume /app/data existe e tem permissoes.

### Port already in use

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "netstat -tlnp | grep 8090"
```

## Success Criteria

- [ ] 2 containers running (db, backend, frontend)
- [ ] Website accessible at http://ubots.monteirotech.com.br
- [ ] API responds at /api/dashboard
- [ ] Portal do cliente at /solicitar
- [ ] Dashboard de gestao at /dashboard
- [ ] Nginx proxy configured for ubots.monteirotech.com.br
- [ ] No other containers affected
