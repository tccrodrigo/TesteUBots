# C4 - Nivel 1: System Context

## Sistema: FlowPay Atendimentos

Sistema de distribuicao e monitoramento de atendimentos para a central de relacionamento da FlowPay.

## Atores / Sistemas Externos

| Ator/Sistema | Tipo | Interacao |
|--------------|------|-----------|
| Gestor da FlowPay | Pessoa | Acessa o Dashboard para monitorar atendimentos em tempo real |
| Sistema de Origem (futuro) | Sistema externo | Envia solicitacoes de atendimento via API REST |
| Navegador Web | Software | Renderiza o Dashboard ReactJS |
| SQL Server | Software | Persistencia de dados |

## Diagrama Contextual

```
  ┌──────────────┐                    ┌───────────────────────┐
  │    Gestor     │─────visualiza─────►│  FlowPay Atendimentos  │
  │  FlowPay      │                    │  (Sistema)             │
  └──────────────┘                    │  ┌──────────────────┐  │
                                      │  │  Backend Spring   │  │
                                      │  │  Boot + SQL Server│  │
                                      │  └──────────────────┘  │
                                      │  ┌──────────────────┐  │
                                      │  │  Frontend ReactJS │  │
                                      │  │  (Dashboard)      │  │
                                      │  └──────────────────┘  │
                                      └───────────────────────┘
```

## Descricao

O sistema recebe solicitacoes de atendimento (via API REST), classifica por assunto, roteia para o time competente, distribui entre atendentes livres (max 3 simultaneos) ou enfileira quando necessario. O gestor acompanha tudo via Dashboard em tempo real (WebSocket).
