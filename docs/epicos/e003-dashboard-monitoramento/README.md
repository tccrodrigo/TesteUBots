# E003 - Dashboard de Monitoramento

**Epico:** E003
**Objetivo:** Desenvolver a interface de dashboard para que os gestores acompanhem os atendimentos em tempo real.

## Escopo

- Dashboard principal com metricas agregadas
- Visualizacao de filas por time em tempo real
- Status de cada atendente (capacidade usada vs maxima)
- Atualizacao automatica via WebSocket (sem refresh)
- Atendimentos ativos e itens da fila sao clicaveis (abrem modal de detalhes)
- Modal de detalhes permite adicionar observacoes e finalizar atendimento
- Contador de atendimentos por status (pendente, em fila, em atendimento, finalizado)
- Botao "Novo Atendimento" com modal de criacao rapida
- Modal de detalhes ao clicar em um atendimento (com observacoes e finalizar)

## Regras de Negocio

1. O dashboard deve atualizar em tempo real quando:
   - Um novo atendimento for criado
   - Um atendimento for atribuido
   - Um atendimento entrar na fila
   - Um atendimento for finalizado
   - Um atendente for ativado/desativado
2. Os dados vem do backend via WebSocket (push) e nao por polling.
3. A interface deve ser clara, utilitaria e orientada a monitoramento (nao marketing).

## User Stories

| ID | Nome | Status |
|----|------|--------|
| US-008 | Dashboard de Acompanhamento | Pendente |
| US-009 | Monitorar Filas em Tempo Real | Pendente |
| US-010 | Metricas de Atendimento | Pendente |

## Bounded Context

[Monitoramento - Generic Subdomain](../../BOUNDED_CONTEXTS.md#bc3---monitoramento-generic-subdomain)

## Links

- [Indice de epicos e US](../US.md)
- [Plano de Implementacao](../../PLANO_IMPLEMENTACAO.md)
