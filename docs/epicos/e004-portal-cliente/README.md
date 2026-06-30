# E004 - Portal do Cliente (Solicitacao de Atendimento)

**Epico:** E004
**Objetivo:** Desenvolver uma pagina dedicada para o cliente abrir solicitacoes de atendimento, separada da central de gestao (dashboard).

## Contexto

A aplicacao agora possui **duas experiencias distintas**:

1. **Portal do Cliente** (`/solicitar`): pagina onde o cliente submete uma solicitacao de atendimento. Foco em simplicidade e clareza. Sem acesso a dados de gestao.
2. **Dashboard de Gestao** (`/dashboard`): central de monitoramento para gestores, com metricas, filas em tempo real, status de atendentes e acao de finalizar atendimentos.

O portal do cliente e a porta de entrada para o fluxo de distribuicao (E001). Apos o cliente submeter a solicitacao, o backend classifica o assunto, roteia para o time competente e distribui/enfileira automaticamente.

## Escopo

- Pagina de solicitacao com formulario de abertura de atendimento
- Campos: assunto (obrigatorio), descricao (opcional), prioridade (opcional)
- Preview em tempo real do time de destino conforme o cliente digita o assunto
- Tela de confirmacao apos submeter (mostrando status e time responsavel)
- Navegacao (link/menu) entre o portal do cliente e o dashboard de gestao

## Regras de Negocio

1. O assunto determina o time de destino (mesma regra de roteamento do E001).
2. O cliente nao precisa escolher o time - o sistema classifica automaticamente.
3. Apos submeter, o cliente recebe uma confirmacao com o ID do atendimento e o status inicial (EM_ATENDIMENTO ou EM_FILA).
4. A prioridade e opcional (default 0); o cliente pode nao ter nocao dela, mas o campo esta disponivel para escalonamento.

## User Stories

| ID | Nome | Status |
|----|------|--------|
| US-011 | Portal do Cliente - Solicitar Atendimento | Implementado |
| US-012 | Confirmacao de Solicitacao | Implementado |
| US-013 | Navegacao entre Portal e Dashboard | Implementado |
| US-014 | Modal de Criacao Rapida no Dashboard | Implementado |
| US-015 | Detalhes do Atendimento via Modal | Implementado |
| US-016 | Landing Page com Escolha de Acesso | Implementado |
| US-017 | PrioridadeSlider com Descricoes | Implementado |

## Bounded Context

Integracao com [Distribuicao - Core Domain](../e001-distribuicao-atendimentos/README.md) via API REST (`POST /api/atendimentos`).

## Links

- [Indice de epicos e US](../US.md)
- [Plano de Implementacao](../../PLANO_IMPLEMENTACAO.md)
- [Dashboard de Gestao (E003)](../e003-dashboard-monitoramento/README.md)
