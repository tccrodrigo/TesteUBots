# Arquitetura - FlowPay Atendimentos

> Visao geral da arquitetura DDD multi-stack do sistema de distribuicao e monitoramento.

## Diagrama de Alto Nivel

```
                         ┌─────────────────────────────────┐
                         │         Navegador (Gestor)        │
                         │     ReactJS Dashboard (Vite)     │
                         └──────────┬───────────┬──────────┘
                                    │ HTTP      │ WebSocket (STOMP)
                                    ▼           ▼
                    ┌───────────────────────────────────────┐
                    │     Backend Java Spring Boot           │
                    │                                       │
                    │  ┌─────────┐  ┌──────────┐  ┌──────┐ │
                    │  │Distribu.│  │Atendentes │  │Monit.│ │
                    │  │ (Core)  │  │(Supporting│  │(Gen) │ │
                    │  │  DDD    │  │   DDD)    │  │ DDD │ │
                    │  └────┬────┘  └─────┬────┘  └──┬───┘ │
                    │       │ events     │ events    │     │
                    └───────┼────────────┼───────────┼─────┘
                            ▼            ▼           ▼
                    ┌──────────────────────────────────────┐
                    │        Microsoft SQL Server            │
                    │   times | atendentes | atendimentos   │
                    └────────────────────────────────────────┘
```

## Camadas DDD (Clean Architecture)

```
┌────────────────────────────────────────────────────┐
│  Presentation (Controllers / React Pages)           │  ← depende de todas
├────────────────────────────────────────────────────┤
│  Application (Use Cases / Hooks / Services)         │  ← depende de domain
├────────────────────────────────────────────────────┤
│  Infrastructure (JPA / Axios / WebSocket impl)      │  ← implementa domain
├────────────────────────────────────────────────────┤
│  Domain (Entities / Value Objects / Domain Services) │  ← sem dependencias externas
└────────────────────────────────────────────────────┘
```

Regras de dependencia (da skill ddd-architecture-validator):

- **Domain** NAO importa application, infrastructure ou presentation.
- **Application** importa apenas domain.
- **Infrastructure** implementa interfaces de domain; nao importa presentation.
- **Presentation** pode importar todas (mas prefere application services).

## Bounded Contexts e Relacionamentos

```
  ┌─────────────┐                ┌─────────────┐
  │ Distribuicao│  Customer/     │ Atendentes   │
  │  (Core)     │──Supplier─────►│ (Supporting) │
  │             │  AtendenteRepo │             │
  └──────┬──────┘                └──────┬──────┘
         │ pub: events                  │ pub: events
         ▼                              ▼
  ┌──────────────────────────────────────────┐
  │         Monitoramento (Generic)           │
  │  consome eventos → atualiza read models    │
  └──────────────────────────────────────────┘
```

## Fluxo de Dados - Criacao de Atendimento

```
POST /api/atendimentos
   │
   ▼
[AtendimentoController] → [CriarAtendimentoUseCase]
   │
   ▼
[DistribuicaoService] classifica assunto → resolve Time
   │
   ├── Atendente livre? → atribui, publica AtendimentoAtribuido
   │
   └── Nenhum livre? → enfileira, publica AtendimentoEnfileirado
   │
   ▼
[AtendimentoRepositoryImpl] persiste no SQL Server
   │
   ▼
[WebSocketEventPublisher] notifica frontend
```

## Tecnologias por Container

| Container | Imagem / Stack | Funcao |
|-----------|----------------|--------|
| `db` | `mcr.microsoft.com/azure-sql-edge` | SQL Server (compativel ARM64) |
| `backend` | `eclipse-temurin:17-jre` + JAR | API REST + WebSocket |
| `frontend` | `node:20-slim` + nginx | Dashboard React servido estaticamente |
