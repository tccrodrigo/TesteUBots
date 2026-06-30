# US-014 - Modal de Criacao Rapida no Dashboard

## Epico

[E004 - Portal do Cliente](./README.md)

## Historia

**Como** gestor da FlowPay
**Quero** ter um botao de criacao rapida de atendimento no dashboard
**Para** poder registrar atendimentos manualmente sem precisar ir ao portal do cliente.

## Criterios de Aceitacao

1. O dashboard de gestao possui um botao "Novo Atendimento" no cabecalho.
2. Ao clicar, abre um modal (overlay) com os campos:
   - **Assunto** (texto, obrigatorio) com preview de roteamento em tempo real
   - **Descricao** (textarea, opcional)
   - **Prioridade** (numero, opcional, default 0)
3. O modal pode ser fechado clicando no X, no overlay, ou apertando Cancelar.
4. O botao de submit so fica habilitado com assunto preenchido.
5. Ao submeter, `POST /api/atendimentos` e chamado e o modal fecha automaticamente.
6. O dashboard atualiza em tempo real via WebSocket apos a criacao.
7. Mensagens de erro da API sao exibidas dentro do modal.

## Fluxo de Telas / Endpoints

- Componente: `CriarAtendimentoModal` em `presentation/components/`
- `POST /api/atendimentos`

## Status

Implementado

## Notas Tecnicas

- O modal e controlado por estado (`modalOpen`) no `DashboardPage`.
- O componente `CriarAtendimentoModal` recebe `open`, `onClose`, e `onCreated` como props.
- O preview de roteamento e o mesmo usado no portal do cliente (`resolverTimePreviedo`).
- O overlay usa `onClick` para fechar e o conteudo usa `stopPropagation` para evitar fechamento acidental.
