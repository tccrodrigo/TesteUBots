# US-005 - Cadastrar Atendente

## Epico

[E002 - Gestao de Atendentes e Times](./README.md)

## Historia

**Como** administrador da FlowPay
**Quero** cadastrar um atendente e vincula-lo a um time
**Para** que ele possa receber e atender solicitacoes do time competente.

## Criterios de Aceitacao

1. `POST /api/atendentes` recebe `{ "nome": string, "timeId": UUID, "capacidadeMaxima": int (opcional, default 3) }`.
2. O atendente e persistido com `ativo = true`, `atendimentosAtivos = 0`.
3. `capacidadeMaxima` nao pode ser menor que 1 (retorna `400 Bad Request`).
4. Se `timeId` nao existir, retorna `404 Not Found`.
5. Retorna `201 Created` com o DTO do atendente.
6. `GET /api/atendentes` lista todos os atendentes com `nome`, `timeId`, `capacidadeMaxima`, `atendimentosAtivos`, `ativo`.
7. `GET /api/atendentes/{id}` retorna detalhes do atendente.

## Fluxo de Telas / Endpoints

- `POST /api/atendentes`
- `GET /api/atendentes`
- `GET /api/atendentes/{id}`

## Status

Pendente

## Notas Tecnicas

- Endpoint: `AtendenteController`
- Use Case: `CadastrarAtendenteUseCase`
- Aggregate Root `Atendente` valida capacidade no construtor (invariante: min 1).
- Mapper `AtendenteMapper` converte entre domain entity e `AtendenteJPAEntity`.
