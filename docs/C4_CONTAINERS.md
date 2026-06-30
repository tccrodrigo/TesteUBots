# C4 - Nivel 2: Containers

## Container 1: Frontend (ReactJS + Vite)

| Atributo | Valor |
|----------|-------|
| Tecnologia | React 18, Vite, react-router-dom |
| Camadas DDD | domain/, application/, infrastructure/, presentation/ |
| Comunicacao | HTTP (axios) + WebSocket (SockJS/STOMP) |
| Porta | 5173 (dev) / 80 (nginx prod) |

### Estrutura

```
frontend/src/
├── domain/         → models puros, enums
├── application/    → hooks (useDashboard, useAtendimentos), services
├── infrastructure/ → httpClient.js, websocketClient.js
└── presentation/   → components/, pages/DashboardPage
```

## Container 2: Backend (Java Spring Boot)

| Atributo | Valor |
|----------|-------|
| Tecnologia | Java 17, Spring Boot 3.x, Spring Web, Spring Data JPA, Spring WebSocket |
| Driver DB | `mssql-jdbc` |
| Camadas DDD | domain/, application/, infrastructure/, presentation/ por bounded context |
| Porta | 8080 |

### Bounded Contexts internos

```
backend/src/main/java/br/com/flowpay/atendimentos/
├── distribuicao/   → domain, application, infrastructure, presentation
├── atendentes/     → domain, application, infrastructure, presentation
└── monitoramento/  → application, infrastructure, presentation
```

## Container 3: Banco de Dados (SQL Server)

| Atributo | Valor |
|----------|-------|
| Tecnologia | Microsoft SQL Server (azure-sql-edge em ARM64) |
| Porta | 1433 |
| Database | `flowpay_atendimentos` |

### Tabelas

- `times` - times de atendimento (Cartoes, Emprestimos, Outros)
- `atendentes` - atendentes com FK para times
- `atendimentos` - atendimentos com status, FK time e atendente
- `fila_atendimentos` - fila ordenada por time

## Container 4: Docker Compose (Orquestracao)

Orquestra os 3 containers acima com rede interna, variaveis de ambiente e depends_on.

## Diagrama de Containers

```
┌──────────────┐        ┌──────────────────┐        ┌──────────────┐
│  Frontend     │──HTTP─►│   Backend         │─JDBC──►│  SQL Server  │
│  React + Vite │◄─WS────│  Spring Boot      │        │              │
│  :5173        │        │  :8080            │        │  :1433       │
└──────────────┘        └──────────────────┘        └──────────────┘
```
