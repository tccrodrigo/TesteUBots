# US-002 - Distribuir Atendimento

## Epico

[E001 - Distribuicao de Atendimentos](./README.md)

## Historia

**Como** sistema de distribuicao
**Quero** atribuir o atendimento a um atendente livre do time responsavel
**Para** que o cliente seja atendido o mais rapido possivel.

## Criterios de Aceitacao

1. Ao criar um atendimento (ou ao reprocessar fila), o sistema busca atendentes do time com `atendimentosAtivos < capacidadeMaxima` e `ativo = true`.
2. Se houver atendente disponivel, atribui o atendimento (atendente.receberAtendimento()).
3. Status do atendimento muda para `EM_ATENDIMENTO`, `atendenteId` preenchido, `assignedAt` preenchido.
4. Se nenhum atendente estiver disponivel, delega para US-003 (enfileirar).
5. Domain event `AtendimentoAtribuido` publicado.
6. Notificacao WebSocket enviada para `/topic/dashboard`.
7. Regra de max 3 atendimentos simultaneos e estritamente respeitada (invariante de dominio).

## Fluxo de Telas / Endpoints

- `POST /api/atendimentos` (dispara automaticamente)
- Interno: `DistribuirAtendimentoUseCase`

## Status

Pendente

## Notas Tecnicas

- Domain Service: `DistribuicaoService.distribuir(atendimento, time)`.
- A busca de atendente livre usa `AtendenteRepository.findDisponiveisByTimeId(timeId)`.
- Em ambiente concorrente, usar `@Transactional` com lock para evitar race condition (dois atendimentos atribuidos ao mesmo atendente excedendo capacidade).
- O aggregate `Atendente` valida `podeReceberAtendimento()` antes de atribuir (invariante protegida no dominio).
