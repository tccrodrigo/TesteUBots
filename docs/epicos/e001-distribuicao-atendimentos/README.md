# E001 - Distribuicao de Atendimentos

**Epico:** E001
**Objetivo:** Implementar a logica central de recebimento, classificacao, roteamento, distribuicao e fila de atendimentos.

## Escopo

- Receber solicitacao de atendimento via API REST
- Classificar o assunto e determinar o time responsavel
- Distribuir entre atendentes livres do time (max 3 simultaneos)
- Enfileirar quando todos os atendentes do time estiverem ocupados
- Reprocessar fila ao liberar atendente (finalizar atendimento)
- Notificar alteracoes via WebSocket

## Regras de Negocio

1. Assunto contendo "cartao" → Time Cartoes
2. Assunto contendo "emprestimo" → Time Emprestimos
3. Demais assuntos → Time Outros Assuntos
4. Cada atendente atende no maximo 3 simultaneamente
5. Fila e ordenada por prioridade (default 0) + timestamp de entrada
6. Ao finalizar um atendimento, o atendente libera capacidade e o proximo da fila e atribuido

## User Stories

| ID | Nome | Status |
|----|------|--------|
| US-001 | Criar Atendimento | Pendente |
| US-002 | Distribuir Atendimento | Pendente |
| US-003 | Enfileirar Atendimento | Pendente |
| US-004 | Finalizar Atendimento | Pendente |

## Bounded Context

[Distribuicao - Core Domain](../../BOUNDED_CONTEXTS.md#bc1---distribuicao-core-domain)

## Links

- [Indice de epicos e US](../US.md)
- [Plano de Implementacao](../../PLANO_IMPLEMENTACAO.md)
