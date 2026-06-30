# US-010 - Metricas de Atendimento

## Epico

[E003 - Dashboard de Monitoramento](./README.md)

## Historia

**Como** gestor da FlowPay
**Quero** visualizar metricas agregadas de atendimentos
**Para** tomar decisoes estrategicas sobre a operacao da central.

## Criterios de Aceitacao

1. O dashboard exibe contadores globais por status:
   - Pendentes (nao processados)
   - Em Fila (aguardando atendente)
   - Em Atendimento (sendo atendidos)
   - Finalizados (concluidos)
2. Por time, exibe: atendimentos ativos, tamanho da fila, atendentes disponiveis vs total.
3. Exibe taxa de ocupacao por time (atendentes ocupados / total de atendentes ativos).
4. Metricas atualizam em tempo real via WebSocket.
5. `MetricaCard` component renderiza cada metrica individualmente.
6. Layout responsivo (desktop e mobile).

## Fluxo de Telas / Endpoints

- `GET /api/dashboard` (metricas inclusas no DashboardDTO)
- WebSocket: metricas atualizadas no mesmo push do `/topic/dashboard`

## Status

Pendente

## Notas Tecnicas

- As metricas sao read models projetados a partir de domain events (nao queries pesadas em cada request).
- `DashboardApplicationService` calcula metricas a partir dos read models em memoria ou queries otimizadas.
- `MetricaAtendimentoDTO` e `FilaSnapshotDTO` compoem o `DashboardDTO`.
- No frontend, `MetricaCard` e reutilizavel (recebe titulo, valor, e tipo de highlight).
