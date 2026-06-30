---
name: vps-connect
description: >
  SSH connection to SyncShort/<OTHER_APP> VPS (Hostinger).
  Use when user says "conectar na VPS", "acessar VPS", "ssh VPS",
  "validar na VPS", "ver no servidor", "VPS", or asks to check the
  production server.
---

## VPS Connection

**Host**: `<VPS_HOST>`
**User**: `<VPS_USER>`
**SSH Key**: `<SSH_KEY_PATH>`

### Basic SSH

```bash
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> "<command>"
```

### Root access

Root password: `<ROOT_PASSWORD>`. User `<VPS_USER>` has VERY limited sudo (nginx, cp, chown only).

For privileged operations, run command inside Docker container as root:

```bash
# Remove files/dirs owned by root
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "docker run --rm -v /home/<VPS_USER>/<dir>:/target alpine sh -c 'rm -rf /target/<file>'"

# Check disk usage
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "df -h && echo '---' && docker system df"

# Check Docker data dirs (requires root)
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "docker run --rm -v /var/lib/docker:/docker-data alpine du -sh /docker-data/* 2>/dev/null | sort -rh | head -10"
```

### Cleanup & disk space

```bash
# Check biggest dirs in home
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "du -sh /home/<VPS_USER>/* 2>/dev/null | sort -rh | head -20"

# Docker cleanup (usually 0B if everything in use)
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "docker builder prune -af && docker system prune -af && docker volume prune -f"

# Remove old project dirs with root-owned files
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "docker run --rm -v /home/<VPS_USER>/<old_dir>:/target alpine sh -c 'rm -rf /target' && rmdir ~/old_dir"
```

### Key directories on VPS

```
~/<OTHER_APP>/          # GestorSass app (Docker Compose)
~/<OTHER_APP>/        # <OTHER_APP> app (Docker Compose)
```

### <OTHER_APP> management

```bash
# Check backend logs
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "cd ~/<OTHER_APP> && docker compose logs backend --tail 50"

# Check scheduler/queue jobs
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "echo '<ROOT_PASSWORD>' | sudo -S docker exec <OTHER_CONTAINER> curl -s http://localhost:3001/api/queue"

# Run a scheduled job manually
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "echo '<ROOT_PASSWORD>' | sudo -S docker exec <OTHER_CONTAINER> curl -s -X POST http://localhost:3001/api/queue/run-now/<job_id>"

# Check .env (SYSTEM_API_TOKEN, etc.)
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "cat ~/<OTHER_APP>/.env | grep -i 'SYSTEM_API_TOKEN\|SHOPEE\|NEWS'"

# Restart backend
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "cd ~/<OTHER_APP> && docker compose restart backend"
```

### GestorSass management

```bash
# Check <OTHER_APP> database (VPS credenciais, etc.)
ssh -i <SSH_KEY_PATH> <VPS_USER>@<VPS_HOST> \
  "echo '<ROOT_PASSWORD>' | sudo -S docker exec <OTHER_CONTAINER> psql -U <OTHER_APP> -d <OTHER_APP> -c \"SELECT nome, ip, provider FROM \\\"VPS\\\" LIMIT 5;\""
```
