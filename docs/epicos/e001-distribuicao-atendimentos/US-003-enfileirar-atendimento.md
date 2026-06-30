# US-003 - Enfileirar Atendimento

## Epico

[E001 - Distribuicao de Atendimentos](./README.md)

## Historia

**Como** sistema de distribuicao
**Quero** enfileirar o atendimento quando todos os atendentes do time estiverem ocupados
**Para** que ele seja distribuido assim que um atendente ficar livre.

## Criterios de Aceitacao

1. Quando `DistribuicaoService` nao encontra atendente disponivel no time, o atendimento entra na fila.
2. Status do atendimento muda para `EM_FILA`.
3. O atendimento e adicionado a `FilaAtendimento` do time, ordenado por `prioridade` (maior primeiro) e depois por `createdAt` (FIFO).
4. Domain event `AtendimentoEnfileirado` publicado.
5. Notificacao WebSocket enviada (fila atualizada no dashboard).
6. `GET /api/filas/{timeId}` retorna a fila ordenada do time.

## Fluxo de Telas / Endpoints

- `GET /api/filas/{timeId}`
- Interno: enfileiramento dentro de `DistribuicaoService`

## Status

Pendente

## Notas Tecnicas

- Aggregate `FilaAtendimento` mantem a ordenacao internamente (metodo `enfileirar()`).
- A persistencia da fila pode ser via tabela `fila_atendimentos` ou recalculada por query (ordenada por prioridade + timestamp).
- A posicao na fila e calculada dinamicamente; ao atender um item, os demais subiram de posicao automaticamente.
