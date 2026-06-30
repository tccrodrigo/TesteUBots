# US-001 - Criar Atendimento

## Epico

[E001 - Distribuicao de Atendimentos](./README.md)

## Historia

**Como** sistema de origem (ou atendente via API)
**Quero** criar uma nova solicitacao de atendimento informando o assunto
**Para** que o sistema possa classifica-la e iniciar o processo de distribuicao.

## Criterios de Aceitacao

1. `POST /api/atendimentos` recebe `{ "assunto": string, "descricao": string (opcional), "prioridade": int (opcional, default 0) }`.
2. O sistema classifica o assunto e determina o `TipoTime` (CARTOES, EMPRESTIMOS, OUTROS).
3. O atendimento e persistido com status `PENDENTE` e `timeId` preenchido.
4. Apos a criacao, o sistema invoca automaticamente o fluxo de distribuicao (US-002).
5. Retorna `201 Created` com o DTO do atendimento (id, status, timeId).
6. Se o assunto for vazio, retorna `400 Bad Request`.
7. Domain event `AtendimentoCriado` e publicado.

## Fluxo de Telas / Endpoints

- `POST /api/atendimentos`

## Status

Pendente

## Notas Tecnicas

- Endpoint: `AtendimentoController.criar()`
- Use Case: `CriarAtendimentoUseCase`
- A classificacao de assunto → time e feita por `DistribuicaoService.classificarAssunto()` (domain service).
- Atributo `prioridade` permite escalonamento futuro (default 0 = FIFO simples).
- O `timeId` e resolvido por `TimeRepository.findByTipo(tipo)`.
