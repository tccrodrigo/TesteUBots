# US-004 - Finalizar Atendimento

## Epico

[E001 - Distribuicao de Atendimentos](./README.md)

## Historia

**Como** atendente (ou sistema)
**Quero** finalizar um atendimento em andamento
**Para** liberar capacidade do atendente e distribuir o proximo da fila.

## Criterios de Aceitacao

1. `POST /api/atendimentos/{id}/finalizar` muda status para `FINALIZADO`.
2. `finishedAt` preenchido com timestamp atual.
3. O atendente associado tem `atendimentosAtivos` decrementado (`atendente.finalizarAtendimento()`).
4. Domain event `AtendimentoFinalizado` e publicado.
5. Domain event `AtendenteLiberado` e publicado.
6. Se houver itens na fila do time, `ReprocessarFilaUseCase` e invocado: atribui o proximo ao atendente recem-liberado.
7. Notificacao WebSocket enviada para atualizar dashboard (atendimento finalizado + possivel novo atribuido).
8. Se o atendimento ja estiver `FINALIZADO`, retorna `409 Conflict`.

## Fluxo de Telas / Endpoints

- `POST /api/atendimentos/{id}/finalizar`
- Interno: `FinalizarAtendimentoUseCase` → `ReprocessarFilaUseCase`

## Status

Pendente

## Notas Tecnicas

- A liberacao do atendente e o reprocessamento da fila devem ser transacionais juntos para consistencia.
- `ReprocessarFilaUseCase` reinvoca `DistribuicaoService.distribuir()` para o proximo item da fila.
- Caso a fila do time esteja vazia, o atendente simplesmente fica disponivel.
- O evento `AtendenteLiberado` e ouvido pelo BC Monitoramento para atualizar o snapshot de capacidade.
