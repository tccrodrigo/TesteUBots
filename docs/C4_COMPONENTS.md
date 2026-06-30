# C4 - Nivel 3: Components

## Backend - BC Distribuicao (Core Domain)

```
distribuicao/
├── domain/
│   ├── entity/
│   │   ├── Atendimento              (Aggregate Root)
│   │   └── FilaAtendimento          (Entity dentro do aggregate)
│   ├── valueobject/
│   │   ├── Assunto                   (classifica em tipo de time)
│   │   ├── StatusAtendimento         (PENDENTE, EM_FILA, EM_ATENDIMENTO, FINALIZADO)
│   │   └── Prioridade               (INT, ordenacao de fila)
│   ├── event/
│   │   ├── AtendimentoCriado
│   │   ├── AtendimentoAtribuido
│   │   ├── AtendimentoEnfileirado
│   │   └── AtendimentoFinalizado
│   ├── repository/
│   │   └── AtendimentoRepository     (interface)
│   └── service/
│       └── DistribuicaoService       (domain service: regras de capacidade + fila)
├── application/
│   ├── dto/
│   │   ├── CriarAtendimentoDTO
│   │   └── AtendimentoResponseDTO
│   ├── usecase/
│   │   ├── CriarAtendimentoUseCase
│   │   ├── DistribuirAtendimentoUseCase
│   │   ├── FinalizarAtendimentoUseCase
│   │   └── ReprocessarFilaUseCase
│   └── service/
│       └── AtendimentoApplicationService
├── infrastructure/
│   ├── persistence/
│   │   ├── AtendimentoJPAEntity
│   │   ├── AtendimentoRepositoryImpl
│   │   └── AtendimentoMapper
│   ├── messaging/
│   │   └── WebSocketEventPublisher
│   └── config/
│       └── WebSocketConfig
└── presentation/
    └── rest/
        ├── AtendimentoController
        └── FilaController
```

## Backend - BC Atendentes (Supporting)

```
atendentes/
├── domain/
│   ├── entity/
│   │   ├── Atendente                 (Aggregate Root)
│   │   └── Time                      (Entity)
│   ├── valueobject/
│   │   ├── Capacidade                (max 3 simultaneos)
│   │   └── TipoTime                  (CARTOES, EMPRESTIMOS, OUTROS)
│   ├── repository/
│   │   ├── AtendenteRepository       (interface)
│   │   └── TimeRepository            (interface)
│   └── event/
│       └── AtendenteLiberado
├── application/
│   ├── dto/
│   │   ├── AtendenteDTO
│   │   └── TimeDTO
│   ├── usecase/
│   │   ├── CadastrarAtendenteUseCase
│   │   ├── CriarTimeUseCase
│   │   └── AlterarStatusAtendenteUseCase
│   └── service/
│       └── AtendenteApplicationService
├── infrastructure/
│   └── persistence/
│       ├── AtendenteJPAEntity, TimeJPAEntity
│       ├── AtendenteRepositoryImpl, TimeRepositoryImpl
│       └── AtendenteMapper, TimeMapper
└── presentation/
    └── rest/
        ├── AtendenteController
        └── TimeController
```

## Backend - BC Monitoramento (Generic)

```
monitoramento/
├── application/
│   ├── dto/
│   │   ├── DashboardDTO
│   │   ├── MetricaAtendimentoDTO
│   │   └── FilaSnapshotDTO
│   └── service/
│       └── DashboardApplicationService
├── infrastructure/
│   ├── projection/
│   │   └── AtendimentoEventHandler   (ouve domain events e atualiza read models)
│   └── messaging/
│       └── WebSocketDashboardPublisher
└── presentation/
    └── rest/
        ├── DashboardController       (GET /api/dashboard)
        └── WebSocketDashboardController (STOMP /topic/dashboard)
```

## Frontend - Componentes

```
frontend/src/presentation/
├── pages/
│   └── DashboardPage                (layout principal do dashboard)
└── components/
    ├── AtendimentoCard              (card individual de atendimento)
    ├── FilaView                     (visualizacao da fila por time)
    ├── AtendenteStatusCard          (status de um atendente + capacidade)
    ├── MetricaCard                  (card de metrica agregada)
    ├── TimePanel                    (painel por time com atendentes + fila + atendimentos clicaveis)
    ├── RealtimeIndicator            (indicador de conexao WS)
    ├── CriarAtendimentoModal        (modal de criacao rapida de atendimento no dashboard)
    └── DetalhesAtendimentoModal     (modal de detalhes do atendimento com observacoes e finalizar)

## Frontend - Paginas (React Router)

```
frontend/src/presentation/pages/
├── LandingPage                    (pagina inicial: escolha entre cliente e gestor)
├── DashboardPage                  (central de gestao: metricas + paineis + modal criacao rapida)
└── SolicitarAtendimentoPage       (portal do cliente: formulario + preview roteamento + confirmacao)
```
```
