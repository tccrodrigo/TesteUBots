# Indice de Epicos e User Stories - FlowPay Atendimentos

> Documento central de rastreio de requisitos. Cada US tem arquivo individual no diretorio do seu epico.

## Epicos

| ID | Epico | Objetivo | Link |
|----|-------|----------|------|
| E001 | Distribuicao de Atendimentos | Implementar a logica core de criacao, roteamento, distribuicao e fila de atendimentos | [e001-distribuicao-atendimentos](./epicos/e001-distribuicao-atendimentos/README.md) |
| E002 | Gestao de Atendentes e Times | Permitir cadastro de atendentes, times e controle de capacidade | [e002-gestao-atendentes-times](./epicos/e002-gestao-atendentes-times/README.md) |
| E003 | Dashboard de Gestao (Monitoramento) | Central de acompanhamento em tempo real para gestores, com metricas, filas e acoes | [e003-dashboard-monitoramento](./epicos/e003-dashboard-monitoramento/README.md) |
| E004 | Portal do Cliente (Solicitacao) | Pagina dedicada para o cliente abrir solicitacoes de atendimento, separada da central de gestao | [e004-portal-cliente](./epicos/e004-portal-cliente/README.md) |

## Arquitetura de Paginas

A aplicacao possui **duas experiencias separadas** com navegacao via React Router:

| Rota | Pagina | Publico | Descricao |
|------|--------|---------|-----------|
| `/` | → redireciona para `/solicitar` | - | Redirecionamento automatico |
| `/solicitar` | SolicitarAtendimentoPage | Cliente | Formulario de abertura de atendimento com preview de roteamento e tela de confirmacao |
| `/dashboard` | DashboardPage | Gestor | Central de monitoramento em tempo real com metricas, filas, atendentes e acao de finalizar |

## Matriz de User Stories

| ID | Nome | Epico | Status | Backend | Frontend | Testes |
|----|------|-------|--------|---------|----------|--------|
| US-001 | Criar Atendimento | E001 | Implementado | Implementado | N/A | Implementado |
| US-002 | Distribuir Atendimento | E001 | Implementado | Implementado | N/A | Implementado |
| US-003 | Enfileirar Atendimento | E001 | Implementado | Implementado | N/A | Implementado |
| US-004 | Finalizar Atendimento | E001 | Implementado | Implementado | N/A | Implementado |
| US-005 | Cadastrar Atendente | E002 | Implementado | Implementado | N/A | Implementado |
| US-006 | Criar Time | E002 | Implementado | Implementado | N/A | Implementado |
| US-007 | Gerenciar Capacidade de Atendente | E002 | Implementado | Implementado | N/A | Implementado |
| US-008 | Dashboard de Acompanhamento | E003 | Implementado | Implementado | Implementado | Implementado |
| US-009 | Monitorar Filas em Tempo Real | E003 | Implementado | Implementado | Implementado | Implementado |
| US-010 | Metricas de Atendimento | E003 | Implementado | Implementado | Implementado | Implementado |
| US-011 | Portal do Cliente - Solicitar Atendimento | E004 | Implementado | N/A | Implementado | Implementado |
| US-012 | Confirmacao de Solicitacao | E004 | Implementado | N/A | Implementado | Implementado |
| US-013 | Navegacao entre Portal e Dashboard | E004 | Implementado | N/A | Implementado | Implementado |
| US-014 | Modal de Criacao Rapida no Dashboard | E004 | Implementado | N/A | Implementado | Implementado |
| US-015 | Detalhes do Atendimento via Modal | E004 | Implementado | Implementado | Implementado | Implementado |
| US-016 | Landing Page com Escolha de Acesso | E004 | Implementado | N/A | Implementado | Implementado |
| US-017 | PrioridadeSlider com Descricoes | E004 | Implementado | N/A | Implementado | Implementado |

## Convencoes

- **Formato das historias:** Como / Quero / Para
- **Status:** Pendente | Especificado | Em testes | Implementado | Parcial
- **Criterios de aceitacao:** listados numerados no arquivo individual de cada US
- **Fluxo de telas/endpoints:** documentado em cada arquivo de US
- **Notas tecnicas:** decisoes arquiteturais e dependencias no arquivo individual

## Ordem de Implementacao Recomendada

1. US-006 (Criar Time) - pre-requisito para distribuicao
2. US-005 (Cadastrar Atendente) - pre-requisito para distribuicao
3. US-001 (Criar Atendimento) - entrada de dados no sistema
4. US-002 (Distribuir Atendimento) - logica core de roteamento
5. US-003 (Enfileirar Atendimento) - fluxo de fila
6. US-004 (Finalizar Atendimento) - libera atendente e reprocessa fila
7. US-007 (Gerenciar Capacidade) - controle fino de capacidade
8. US-008 (Dashboard) - central de gestao
9. US-009 (Monitorar Filas em Tempo Real) - WS no frontend
10. US-010 (Metricas) - dados agregados
11. US-013 (Navegacao) - routing entre portal e dashboard
12. US-011 (Portal do Cliente) - pagina de solicitacao
13. US-012 (Confirmacao) - tela de sucesso apos solicitar
14. US-014 (Modal de Criacao Rapida) - acao rapida no dashboard
15. US-015 (Detalhes via Modal) - clique no atendimento abre detalhes + observacoes
16. US-016 (Landing Page) - pagina inicial com escolha de acesso
17. US-017 (PrioridadeSlider) - slider de temperatura 0-5 com descricoes

## Links Rapidos

- [Plano de Implementacao](./PLANO_IMPLEMENTACAO.md)
- [Arquitetura](./ARQUITETURA.md)
- [Bounded Contexts](./BOUNDED_CONTEXTS.md)
- [Regras de Camadas DDD](./DDD_LAYER_RULES.md)
