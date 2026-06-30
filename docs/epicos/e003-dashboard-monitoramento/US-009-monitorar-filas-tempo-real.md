# US-009 - Monitorar Filas em Tempo Real

## Epico

[E003 - Dashboard de Monitoramento](./README.md)

## Historia

**Como** gestor da FlowPay
**Quero** ver as filas de cada time atualizando em tempo real
**Para** identificar gargalos e redistribuir atendentes quando necessario.

## Criterios de Aceitacao

1. O backend publica atualizacoes no topico WebSocket `/topic/dashboard` sempre que a fila de um time muda.
2. O frontend subscreve no topico e atualiza a `FilaView` sem refresh da pagina.
3. Cada `FilaView` mostra: posicao na fila, assunto, prioridade, tempo desde entrada.
4. Quando um atendimento sai da fila (atribuido), a view atualiza imediatamente.
5. Quando um atendimento entra na fila, aparece na posicao correta.
6. Indicador visual do tamanho da fila por time (badge/contador).

## Fluxo de Telas / Endpoints

- WebSocket: `/topic/dashboard` (STOMP)
- Componente: `FilaView` (dentro de `TimePanel`)

## Status

Pendente

## Notas Tecnicas

- Backend: `WebSocketDashboardPublisher` publica `DashboardDTO` no topico STOMP.
- Configuracao WebSocket: `WebSocketConfig` com `@EnableWebSocketMessageBroker`, endpoint `/ws`, broker prefix `/topic`.
- Frontend: `websocketClient.js` usando `@stomp/stompjs` + `sockjs-client`.
- Hook: `useDashboard()` subscreve no topico e mantem estado atualizado.
- A publicacao no topico e disparada pelo `AtendimentoEventHandler` (ouve domain events e chama o publisher).
