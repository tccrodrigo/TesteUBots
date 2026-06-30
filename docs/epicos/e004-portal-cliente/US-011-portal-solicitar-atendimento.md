# US-011 - Portal do Cliente - Solicitar Atendimento

## Epico

[E004 - Portal do Cliente](./README.md)

## Historia

**Como** cliente da FlowPay
**Quero** acessar uma pagina dedicada para abrir uma solicitacao de atendimento
**Para** que minha solicitacao seja direcionada ao time competente sem precisar saber qual time me atende.

## Criterios de Aceitacao

1. A rota `/solicitar` renderiza a pagina do portal do cliente.
2. A pagina exibe o branding FlowPay e um formulario com:
   - **Assunto** (campo de texto, obrigatorio)
   - **Descricao** (textarea, opcional) para detalhar a solicitacao
   - **Prioridade** (numero, opcional, default 0)
3. Conforme o cliente digita o assunto, um preview em tempo real mostra para qual time a solicitacao sera direcionada:
   - "cartao" no assunto → "Time Cartoes"
   - "emprestimo" no assunto → "Time Emprestimos"
   - demais → "Time Outros Assuntos"
4. O botao de submit so fica habilitado quando o assunto estiver preenchido.
5. Ao submeter, `POST /api/atendimentos` e chamado com `{ assunto, descricao, prioridade }`.
6. O backend distribui automaticamente (atribui a atendente livre ou enfileira).
7. A pagina de gestao (dashboard) NAO e acessivel a partir do portal do cliente por padrao - existe um link discreto para a central de gestao.

## Fluxo de Telas / Endpoints

- Tela: `/solicitar` (SolicitarAtendimentoPage)
- `POST /api/atendimentos`

## Status

Implementado

## Notas Tecnicas

- Componente: `SolicitarAtendimentoPage` em `presentation/pages/`.
- O preview de roteamento usa a mesma logica de `TipoTime.fromAssunto()` (replicada no frontend em `resolverTimePrevisto`).
- A pagina usa React Router (`react-router-dom`) para navegacao.
- O formulario envia via `criarAtendimento()` do `dashboardService` (application layer).
