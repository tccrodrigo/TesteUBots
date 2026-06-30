# Bounded Contexts - FlowPay Atendimentos

## BC1 - Distribuicao (Core Domain)

**Responsabilidade:** Logica central de negocio - receber solicitacoes, classificar por assunto, rotear ao time, distribuir entre atendentes livres ou enfileirar.

### Aggregate Root: Atendimento

```
Atendimento
├── id: AtendimentoId (UUID)
├── assunto: Assunto (value object)
├── status: StatusAtendimento (enum)
├── timeId: TimeId (FK logica)
├── atendenteId: AtendenteId (FK logica, nullable)
├── prioridade: Prioridade
├── createdAt, assignedAt, finishedAt
└── metodos: atribuirA(atendente), finalizar(), enfileirar()
```

### Aggregate Root: FilaAtendimento

```
FilaAtendimento (por time)
├── timeId: TimeId
├── itens: List<FilaItem> (ordenados por prioridade + timestamp)
└── metodos: enfileirar(atendimento), proximo(), remover(atendimentoId), tamanho()
```

### Invariantes de dominio

1. Um atendente nao pode ter mais de `Capacidade.MAX` (3) atendimentos em `EM_ATENDIMENTO` simultaneamente.
2. Um atendimento so pode estar em um time por vez.
3. Atendimento em `EM_ATENDIMENTO` deve ter `atendenteId` nao nulo.
4. Atendimento `FINALIZADO` deve ter `finishedAt` preenchido.

### Domain Events (publicados por Distribuicao)

- `AtendimentoCriado` - ao receber nova solicitacao
- `AtendimentoAtribuido` - ao atribuir a um atendente
- `AtendimentoEnfileirado` - ao entrar na fila
- `AtendimentoFinalizado` - ao concluir atendimento

### Repositories (interfaces em domain)

- `AtendimentoRepository` - save, findById, findByStatus, findByTimeId
- `FilaRepository` - findfilaByTimeId, enqueue, dequeue, remove

---

## BC2 - Atendentes (Supporting Subdomain)

**Responsabilidade:** Gestao de atendentes, times e controle de capacidade.

### Aggregate Root: Atendente

```
Atendente
├── id: AtendenteId (UUID)
├── nome: String
├── timeId: TimeId
├── capacidade: Capacidade (value object, max=3)
├── atendimentosAtivos: int (contador)
├── ativo: boolean
└── metodos: podeReceberAtendimento(), receberAtendimento(), finalizarAtendimento(), ativar(), desativar()
```

### Entity: Time

```
Time
├── id: TimeId (UUID)
├── nome: String
├── tipo: TipoTime (CARTOES, EMPRESTIMOS, OUTROS)
└── metodos: podeAtenderAssunto(assunto) (match por tipo)
```

### Value Objects

- `Capacidade` - imutavel, `maxima=3`, metodos `disponivel()` e `estaCheio()`
- `TipoTime` - enum que mapeia assuntos a times

### Mapeamento Assunto → Time

| Assunto contem | TipoTime |
|----------------|----------|
| "cartao" | CARTOES |
| "emprestimo" | EMPRESTIMOS |
| (demais) | OUTROS |

### Domain Events (publicados por Atendentes)

- `AtendenteLiberado` - quando atendente.finalizarAtendimento() reduz contador ativo

---

## BC3 - Monitoramento (Generic Subdomain)

**Responsabilidade:** Consolidar metricas e prover dados em tempo real para o dashboard.

### Read Models (projetados a partir de eventos)

- `MetricaAtendimento` - totais por status, por time, tempo medio
- `SnapshotFila` - estado atual das filas por time
- `SnapshotAtendentes` - estado de capacidade de cada atendente

### Application Service

- `DashboardApplicationService.getDashboard()` - agrega read models em `DashboardDTO`

### WebSocket

- Topico STOMP: `/topic/dashboard`
- Publica `DashboardDTO` sempre que um domain event altera read models

---

## Context Map (Relacionamentos)

| De | Para | Tipo | Descricao |
|----|------|------|-----------|
| Distribuicao | Atendentes | Customer/Supplier | Distribuicao consome `AtendenteRepository` para buscar atendentes livres |
| Distribuicao | Monitoramento | Published Language | Publica domain events consumidos pelo Monitoramento |
| Atendentes | Monitoramento | Published Language | Publica `AtendenteLiberado` consumido pelo Monitoramento |
| Frontend | Backend | HTTP + WebSocket | Consome API REST e subscreve em `/topic/dashboard` |

### Anti-Corruption Layer

Nao e necessaria ACL explicita pois os contextos compartilham o mesmo bounded space e usam interfaces de dominio. O Monitoramento usa eventos publicados (Published Language) para evitar acoplamento direto com a logica de Distribuicao.
