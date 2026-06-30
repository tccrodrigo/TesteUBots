# US-007 - Gerenciar Capacidade de Atendente

## Epico

[E002 - Gestao de Atendentes e Times](./README.md)

## Historia

**Como** gestor da FlowPay
**Quero** visualizar e controlar a capacidade de cada atendente
**Para** garantir que nenhum atendente exceda o limite de 3 atendimentos simultaneos e poder ativar/desativar atendentes.

## Criterios de Aceitacao

1. `GET /api/atendentes/{id}` retorna `capacidadeMaxima`, `atendimentosAtivos` e `disponivel` (boolean).
2. `disponivel = true` quando `ativo = true` e `atendimentosAtivos < capacidadeMaxima`.
3. `PATCH /api/atendentes/{id}/status` recebe `{ "ativo": boolean }` e ativa/desativa o atendente.
4. Um atendente desativado nao recebe novos atendimentos, mas mantem os atuais.
5. O dashboard mostra em tempo real quantos atendimentos cada atendente tem ativos vs capacidade.
6. Capacidade e representada como Value Object `Capacidade` (imutavel, `maxima` e `atual`).

## Fluxo de Telas / Endpoints

- `GET /api/atendentes/{id}`
- `PATCH /api/atendentes/{id}/status`
- WebSocket: atualizacoes de capacidade refletidas no dashboard

## Status

Pendente

## Notas Tecnicas

- Use Case: `AlterarStatusAtendenteUseCase`.
- Value Object `Capacidade` com metodos `disponivel()` e `estaCheia()`.
- A regra de max 3 e uma invariante de dominio protegida no aggregate `Atendente`.
- Ao desativar um atendente, seus atendimentos ativos continuam; ao finaliza-los, o atendente nao recebe novos da fila.
