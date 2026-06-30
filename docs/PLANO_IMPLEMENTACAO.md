# Plano de Implementacao - FlowPay Atendimentos

> Software de Distribuicao e Monitoramento de Atendimentos para a central de relacionamento da FlowPay.
> **Status:** Planejamento (sem codigo ainda)

---

## 1. Objetivo

Desenvolver um sistema full-stack que distribua atendimentos entre os times da central de relacionamento da FlowPay e oferea um dashboard de monitoramento em tempo real. A solucao deve seguir arquitetura Domain-Driven Design (DDD), com backend em Java Spring Boot + SQL Server e frontend em ReactJS.

## 2. O Problema de Negocio

A FlowPay possui 3 times de atendimento:

| Time | Assuntos atendidos |
|------|--------------------|
| Time Cartoes | "Problemas com cartao" |
| Time Emprestimos | "Contratacao de emprestimo" |
| Time Outros Assuntos | Demais assuntos |

### Politica de distribuicao (regras de negocio)

1. **Capacidade:** Cada atendente pode atender no maximo **3 pessoas simultaneamente**.
2. **Fila:** Quando todos os atendentes de um time estao ocupados, os atendimentos sao **enfileirados** e distribuidos assim que um atendente ficar livre.
3. **Roteamento:** O atendimento e direcionado ao time correspondente com base no assunto informado.

## 3. Stack Tecnologica

| Camada | Tecnologia |
|--------|-----------|
| Backend | Java 17 + Spring Boot 3.x |
| Banco de Dados | Microsoft SQL Server (MSSQL) |
| Frontend | React 18 + Vite |
| Comunicacao real-time | WebSocket (STOMP over SockJS) |
| Containerizacao | Docker + Docker Compose |

### Justificativa de escolhas

- **SQL Server:** requisito obrigatorio do desafio; driver `mssql-jdbc` no Spring Boot.
- **WebSocket:** o dashboard precisa ser "tempo real"; STOMP/SockJS e o padrao Spring para push de eventos.
- **DDD em ambas as stacks:** garante separacao de responsabilidades e manutenibilidade.

## 4. Estrutura de Pastas do Projeto

```
Ubots/                                  (raiz do repositorio)
├── docs/                               # toda a documentacao (este plano)
│   ├── INDEX.md
│   ├── PLANO_IMPLEMENTACAO.md
│   ├── ARQUITETURA.md
│   ├── US.md
│   ├── C4_CONTEXT.md
│   ├── C4_CONTAINERS.md
│   ├── C4_COMPONENTS.md
│   ├── BOUNDED_CONTEXTS.md
│   ├── DDD_LAYER_RULES.md
│   └── epicos/
│       ├── e001-distribuicao-atendimentos/
│       ├── e002-gestao-atendentes-times/
│       └── e003-dashboard-monitoramento/
├── backend/                            # Java Spring Boot
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/java/br/com/flowpay/atendimentos/
│       ├── domain/
│       ├── application/
│       ├── infrastructure/
│       └── presentation/
├── frontend/                           # ReactJS + Vite
│   ├── package.json
│   ├── Dockerfile
│   ├── vite.config.js
│   └── src/
│       ├── domain/
│       ├── application/
│       ├── infrastructure/
│       └── presentation/
├── docker-compose.yml
├── .gitignore
└── scripts/
    └── validate-ddd.sh
```

## 5. Arquitetura DDD - Bounded Contexts

O dominio e dividido em **3 Bounded Contexts**:

### BC1 - Distribuicao (Nucleo / Core Domain)
Responsavel pela logica de roteamento, fila e atribuicao de atendimentos a atendentes.
- Aggregate Root: `Atendimento`
- Entidades: `Atendimento`, `FilaAtendimento`
- Value Objects: `Assunto`, `StatusAtendimento`, `Prioridade`
- Domain Services: `DistribuicaoService` (regras de capacidade e fila)
- Domain Events: `AtendimentoCriado`, `AtendimentoAtribuido`, `AtendimentoFinalizado`, `AtendenteLiberado`

### BC2 - Atendentes (Supporting Subdomain)
Responsavel pela gestao de atendentes, times e capacidade.
- Aggregate Root: `Atendente`
- Entidades: `Atendente`, `Time`
- Value Objects: `Capacidade` (max 3), `TipoTime`
- Repositories: `AtendenteRepository`, `TimeRepository`

### BC3 - Monitoramento (Generic Subdomain)
Responsavel por consolidar metricas e prover dados em tempo real para o dashboard.
- Entidades: `MetricaAtendimento`, `SnapshotFila`
- Application Services: `DashboardService`
- Read models projetados a partir dos domain events dos outros contextos.

### Mapa de Contextos (Context Map)

```
 +-------------------+        +-------------------+
 |   Distribuicao    |<-------|    Atendentes     |
 |   (Core Domain)   |  ACL    | (Supporting)      |
 +-------------------+        +-------------------+
          | events (pub)                 ^
          v                             | events (pub)
 +-------------------+                  |
 |  Monitoramento     |-----------------+
 |  (Generic)         |
 +-------------------+
```

- **Distribuicao -> Atendentes:** Customer/Supplier (Distribuicao consome AtendenteRepository).
- **Distribuicao -> Monitoramento:** Published Language via Domain Events.
- **Atendentes -> Monitoramento:** Published Language via Domain Events.

## 6. Estrutura DDD por Stack

### 6.1 Backend (Java Spring Boot)

```
br/com/flowpay/atendimentos/
├── distribuicao/
│   ├── domain/
│   │   ├── entity/          → Atendimento, FilaAtendimento
│   │   ├── valueobject/     → Assunto, StatusAtendimento, Prioridade
│   │   ├── event/           → AtendimentoCriado, AtendimentoAtribuido, ...
│   │   ├── repository/      → AtendimentoRepository (interface)
│   │   └── service/         → DistribuicaoService (domain service)
│   ├── application/
│   │   ├── dto/             → CriarAtendimentoDTO, AtendimentoResponseDTO
│   │   ├── usecase/         → CriarAtendimentoUseCase, DistribuirAtendimentoUseCase, ...
│   │   └── service/         → AtendimentoApplicationService
│   ├── infrastructure/
│   │   ├── persistence/     → AtendimentoRepositoryImpl, AtendimentoJPAEntity
│   │   ├── messaging/       → WebSocketEventPublisher
│   │   └── config/          → WebSocketConfig, JpaConfig
│   └── presentation/
│       └── rest/            → AtendimentoController, FilaController
│
├── atendentes/
│   ├── domain/
│   │   ├── entity/          → Atendente, Time
│   │   ├── valueobject/     → Capacidade, TipoTime
│   │   ├── repository/      → AtendenteRepository, TimeRepository (interfaces)
│   │   └── event/           → AtendenteLiberado
│   ├── application/
│   │   ├── dto/             → AtendenteDTO, TimeDTO
│   │   ├── usecase/         → CadastrarAtendenteUseCase, CriarTimeUseCase
│   │   └── service/         → AtendenteApplicationService
│   ├── infrastructure/
│   │   └── persistence/     → AtendenteRepositoryImpl, TimeRepositoryImpl
│   └── presentation/
│       └── rest/            → AtendenteController, TimeController
│
├── monitoramento/
│   ├── application/
│   │   ├── dto/             → DashboardDTO, MetricaDTO, FilaSnapshotDTO
│   │   └── service/         → DashboardApplicationService
│   ├── infrastructure/
│   │   ├── projection/      → Projeo de read models a partir de eventos
│   │   └── messaging/       → WebSocketDashboardPublisher
│   └── presentation/
│       └── rest/            → DashboardController, WebSocketDashboardController
```

### 6.2 Frontend (ReactJS + Vite)

```
src/
├── domain/
│   ├── models/              → Atendimento.js, Atendente.js, Time.js, Metrica.js
│   └── enums/               → StatusAtendimento, TipoTime
├── application/
│   ├── hooks/               → useAtendimentos, useDashboard, useAtendentes
│   └── services/            → atendimentoService, dashboardService
├── infrastructure/
│   ├── httpClient.js        → axios instance
│   └── websocketClient.js   → SockJS + STOMP
└── presentation/
    ├── components/          → AtendimentoCard, FilaView, AtendenteStatusCard, MetricaCard
│   ├── CriarAtendimentoModal  → modal de criacao rapida de atendimento
│   └── DetalhesAtendimentoModal → modal de detalhes + observacoes ao clicar em atendimento
    ├── pages/
│   ├── DashboardPage           → central de gestao (monitoramento)
│   └── SolicitarAtendimentoPage → portal do cliente (formulario de solicitacao)
```

## 7. Modelo de Dados (SQL Server)

### Tabela `times`
| Coluna | Tipo | Observacao |
|--------|------|------------|
| id | UNIQUEIDENTIFIER (PK) | DEFAULT NEWID() |
| nome | NVARCHAR(100) | NOT NULL |
| tipo | NVARCHAR(50) | CARTOES, EMPRESTIMOS, OUTROS |
| created_at | DATETIME2 | DEFAULT SYSUTCDATETIME() |

### Tabela `atendentes`
| Coluna | Tipo | Observacao |
|--------|------|------------|
| id | UNIQUEIDENTIFIER (PK) | |
| nome | NVARCHAR(200) | NOT NULL |
| time_id | UNIQUEIDENTIFIER (FK) | |
| capacidade_maxima | INT | DEFAULT 3 |
| ativo | BIT | DEFAULT 1 |
| created_at | DATETIME2 | |

### Tabela `atendimentos`
| Coluna | Tipo | Observacao |
|--------|------|------------|
| id | UNIQUEIDENTIFIER (PK) | |
| assunto | NVARCHAR(200) | NOT NULL |
| descricao | NVARCHAR(MAX) | |
| status | NVARCHAR(30) | PENDENTE, EM_FILA, EM_ATENDIMENTO, FINALIZADO |
| time_id | UNIQUEIDENTIFIER (FK) | time responsavel |
| atendente_id | UNIQUEIDENTIFIER (FK, nullable) | NULL ate atribuicao |
| prioridade | INT | DEFAULT 0 |
| created_at | DATETIME2 | |
| assigned_at | DATETIME2 | nullable |
| finished_at | DATETIME2 | nullable |
| observacoes | NVARCHAR(MAX) | nullable, notas internas do atendente |

### Tabela `fila_atendimentos` (ou view derivada)
| Coluna | Tipo | Observacao |
|--------|------|------------|
| id | BIGINT IDENTITY (PK) | |
| atendimento_id | UNIQUEIDENTIFIER (FK) | |
| time_id | UNIQUEIDENTIFIER (FK) | |
| posicao | INT | ordem na fila |
| enfileirado_em | DATETIME2 | |

> **Nota DDD:** As tabelas sao modelos de persistencia (infrastructure). As entidades de dominio nao carregam anotacoes JPA diretamente; usa-se mapeamento entre entidades de dominio e JPA entities na camada de infrastructure.

## 8. API REST - Endpoints Planejados

### Atendimentos (BC Distribuicao)
| Metodo | Path | Descricao |
|--------|------|-----------|
| POST | `/api/atendimentos` | Criar novo atendimento (dispara distribuicao automatica) |
| GET | `/api/atendimentos` | Listar atendimentos (com filtros de status/time) |
| GET | `/api/atendimentos/{id}` | Detalhar atendimento |
| POST | `/api/atendimentos/{id}/finalizar` | Finalizar atendimento (libera atendente) |
| PATCH | `/api/atendimentos/{id}/observacoes` | Adicionar observacoes ao atendimento |
| GET | `/api/filas/{timeId}` | Obter fila de um time |

### Atendentes (BC Atendentes)
| Metodo | Path | Descricao |
|--------|------|-----------|
| POST | `/api/atendentes` | Cadastrar atendente |
| GET | `/api/atendentes` | Listar atendentes |
| GET | `/api/atendentes/{id}` | Detalhar atendente (com atendimentos ativos) |
| PATCH | `/api/atendentes/{id}/status` | Ativar/desativar atendente |
| POST | `/api/times` | Criar time |
| GET | `/api/times` | Listar times |

### Monitoramento (BC Monitoramento)
| Metodo | Path | Descricao |
|--------|------|-----------|
| GET | `/api/dashboard` | Dados agregados para o dashboard |
| WS | `/ws/dashboard` | WebSocket para push de atualizacoes em tempo real |

## 9. Fluxo de Distribuicao (Algoritmo)

```
[Novo Atendimento recebido]
        │
        ▼
[Classificar assunto → determinar Time responsavel]
        │
        ▼
[Buscar atendentes do Time com capacidade < 3]
        │
   ┌────┴────┐
   │ SIM     │ NAO
   ▼         ▼
[Atribuir   [Enfileirar na fila do time]
 ao primeiro]   │
   │            ▼
   ▼        [Aguardar liberacao de atendente]
[Notificar     │
 via WS]        ▼
           [Quando atendente.finalizarAtendimento()]
           → AtendenteLiberado event
           → DistribuicaoService.reprocessarFila(time)
           → Atribuir proximo da fila
           → AtendimentoAtribuido event
           → Notificar via WS
```

## 10. Cronograma de Execucao (Fases)

| Fase | Escopo | Artefatos | Duracao |
|------|--------|-----------|---------|
| F1 | Setup e infraestrutura | docker-compose, pom.xml, package.json, estrutura de pastas DDD | 2-3h |
| F2 | BC Atendentes (backend) | Entidades, repos, use cases, controllers, seed de 3 times | 3-4h |
| F3 | BC Distribuicao (backend) | Logica de distribuicao, fila, domain events, WebSocket | 5-6h |
| F4 | BC Monitoramento (backend) | Dashboard service, read models, endpoints agregados | 2-3h |
| F5 | Frontend - infraestrutura DDD | httpClient, websocketClient, hooks base | 2h |
| F6 | Frontend - Dashboard | DashboardPage, componentes, graficos, fila em tempo real | 4-5h |
| F7 | Testes | Unit tests (domain), integration tests (API), e2e dashboard | 3-4h |
| F8 | Docker e validacao DDD | Dockerfiles, validate-ddd.sh, README final | 1-2h |

## 11. Decisoes Arquiteturais (ADR Summary)

- **ADR-001:** DDD com 3 bounded contexts (Distribuicao core, Atendentes supporting, Monitoramento generic).
- **ADR-002:** SQL Server como banco relacional (requisito do desafio).
- **ADR-003:** WebSocket STOMP/SockJS para real-time no dashboard.
- **ADR-004:** Domain Events para desacoplar Monitoramento de Distribuicao/Atendentes.
- **ADR-005:** Entidades JPA na infrastructure com mappers; dominio puro sem anotacoes de framework.
- **ADR-006:** Capacidade maxima como Value Object imutavel (`Capacidade(3)`), nao hardcoded.
- **ADR-007:** Frontend segue DDD com 4 camadas (domain models, application hooks/services, infrastructure, presentation).

## 12. Checklist de Entrega

- [ ] Backend compila e sobe com Spring Boot
- [ ] SQL Server inicializado com schema e seed de 3 times
- [ ] POST /api/atendimentos cria e distribui corretamente
- [ ] Regra de capacidade (max 3) respeitada
- [ ] Fila funciona quando todos atendentes ocupados
- [ ] Finalizar atendimento reprocessa fila automaticamente
- [ ] GET /api/dashboard retorna metricas agregadas
- [ ] WebSocket pusha atualizacoes em tempo real
- [ ] Frontend Dashboard renderiza e atualiza via WS
- [ ] Docker Compose sobe tudo (db + backend + frontend)
- [ ] `validate-ddd . --strict` passa sem violacoes
- [ ] Clique em atendimento abre modal de detalhes
- [ ] Observacoes podem ser adicionadas e salvas
- [ ] Portal do cliente separado do dashboard de gestao
- [ ] Testes unitarios no dominio (DistribuicaoService)
- [ ] README com instrucoes de execucao

## 13. Riscos e Mitigacoes

| Risco | Impacto | Mitigacao |
|-------|---------|-----------|
| Concorrencia na distribuicao (race condition) | Alto | Usar lock pessimista ou `@Transactional` com isolation adequada ao buscar/atualizar atendente |
| SQL Server em Docker no Apple Silicon | Medio | Usar imagem `mcr.microsoft.com/azure-sql-edge` (compativel ARM64) em vez de `mssql/server` |
| WebSocket em ambiente Docker | Baixo | Configurar CORS e broker relay no Spring |
| Performance de queries de dashboard | Medio | Projetar read models / snapshots ao inves de queries agregadas pesadas |
