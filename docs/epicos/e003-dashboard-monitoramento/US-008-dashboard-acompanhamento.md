# US-008 - Dashboard de Acompanhamento

## Epico

[E003 - Dashboard de Monitoramento](./README.md)

## Historia

**Como** gestor da FlowPay
**Quero** visualizar uma dashboard com todos os atendimentos e atendentes organizados por time
**Para** monitorar o desempenho da central em tempo real e tomar decisoes estrategicas.

## Criterios de Aceitacao

1. `GET /api/dashboard` retorna `DashboardDTO` com:
   - Lista de times (com nome e tipo)
   - Por time: lista de atendentes com `capacidadeMaxima`, `atendimentosAtivos`, `disponivel`
   - Por time: lista de atendimentos ativos (em atendimento)
   - Por time: tamanho da fila atual
   - Contadores globais: total por status (pendente, em fila, em atendimento, finalizado)
2. A pagina `/` (DashboardPage) renderiza os dados em painel por time.
3. Cada time tem um `TimePanel` mostrando: atendentes (com indicador visual de capacidade), atendimentos ativos e fila.
4. Atendentes cheios (3/3) sao destacados visualmente.
5. A conexao WebSocket e indicada (RealtimeIndicator: conectado/desconectado).
6. Design e denso, utilitario, orientado a monitoramento - nao estilo marketing.

## Fluxo de Telas / Endpoints

- `GET /api/dashboard`
- Tela: `/` (DashboardPage)

## Status

Pendente

## Notas Tecnicas

- Application Service: `DashboardApplicationService.getDashboard()`.
- DTO: `DashboardDTO` (agrega `TimeDTO` + `AtendenteDTO` + contadores).
- Frontend: `DashboardPage` em `presentation/pages/`.
- Componentes: `TimePanel`, `AtendenteStatusCard`, `MetricaCard`, `RealtimeIndicator`.
- Carregamento inicial via `GET /api/dashboard`; atualizacoes subsequentes via WebSocket.
