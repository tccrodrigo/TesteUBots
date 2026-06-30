# Skills Utilizadas no Projeto

Este diretorio contem as skills (prompts/instrucoes reutilizaveis) que foram utilizadas durante o desenvolvimento e deploy do FlowPay Atendimentos. Elas estao sanitizadas (sem senhas, IPs, chaves SSH ou credenciais).

## Skills

| Skill | Arquivo | Quando usar |
|-------|---------|-------------|
| **vps-connect** | [vps-connect.md](./vps-connect.md) | Conectar na VPS via SSH, verificar containers, disk space, logs |
| **Deploy-TesteUBots** | [Deploy-TesteUBots.md](./Deploy-TesteUBots.md) | Deploy do TesteUBots na VPS (docker-compose, nginx, validacao) |
| **ddd-architecture-validator** | [ddd-architecture-validator.md](./ddd-architecture-validator.md) | Validar arquitetura DDD nas 4 camadas (domain/application/infrastructure/presentation) |
| **epic-user-story-documentation** | [epic-user-story-documentation.md](./epic-user-story-documentation.md) | Documentar requisitos em epicos e user stories com rastreio de status |

## Como Adaptar para seu Ambiente

Cada skill usa placeholders no lugar de credenciais. Substitua antes de usar:

| Placeholder | Significado |
|-------------|-------------|
| `<VPS_HOST>` | IP ou hostname da VPS |
| `<VPS_USER>` | Usuario SSH da VPS |
| `<SSH_KEY_PATH>` | Caminho da chave SSH (ex: `~/.ssh/minha_chave`) |
| `<ROOT_PASSWORD>` | Senha de root (se necessario) |
| `<DB_PASSWORD>` | Senha do banco de dados |

## Comandos Rapidos

### Validar DDD do projeto

```bash
node ~/.hermes/skills/software-development/ddd-architecture-validator/scripts/validate-ddd.js . --visual --doc=./docs
```

### Deploy na VPS

Seguir o fluxo completo em [Deploy-TesteUBots.md](./Deploy-TesteUBots.md), resumido:

1. Pre-deploy safety check (verificar containers, portas, disk)
2. rsync do codigo para a VPS
3. `docker compose -f docker-compose.prod.yml up -d --build`
4. Configurar nginx reverse proxy
5. Validar endpoints
