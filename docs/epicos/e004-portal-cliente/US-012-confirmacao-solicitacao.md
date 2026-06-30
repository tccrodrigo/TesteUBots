# US-012 - Confirmacao de Solicitacao

## Epico

[E004 - Portal do Cliente](./README.md)

## Historia

**Como** cliente da FlowPay
**Quero** receber uma confirmacao apos submeter minha solicitacao
**Para** saber que meu atendimento foi recebido e qual o seu status inicial.

## Criterios de Aceitacao

1. Apos submeter o formulario, a pagina exibe uma tela de confirmacao com:
   - ID do atendimento gerado
   - Status atual (EM_ATENDIMENTO ou EM_FILA)
   - Time responsavel
2. Se o status for EM_ATENDIMENTO, a mensagem indica que o atendimento ja foi direcionado a um atendente.
3. Se o status for EM_FILA, a mensagem indica que o atendimento esta aguardando um atendente livre e sera atendido em breve.
4. A tela de confirmacao oferece um botao "Nova Solicitacao" para voltar ao formulario.
5. A tela de confirmacao oferece um link para a central de gestao (dashboard).

## Fluxo de Telas / Endpoints

- Tela: `/solicitar` (estado de confirmacao apos submit)
- Resposta de `POST /api/atendimentos` contem `id`, `status`, `timeId`.

## Status

Implementado

## Notas Tecnicas

- O componente `SolicitarAtendimentoPage` gerencia dois estados: `formulario` e `confirmacao`.
- A confirmacao exibe os dados retornados pela API apos a criacao.
- O time responsavel e resolvido a partir do `timeId` retornado (comparado com a lista de times do `/api/times`).
