# US-015 - Detalhes do Atendimento via Modal (Clique no Atendimento)

## Epico

[E004 - Portal do Cliente](./README.md)

## Historia

**Como** gestor da FlowPay
**Quero** clicar em um atendimento ativo ou na fila para ver seus detalhes e adicionar informacoes adicionais
**Para** acompanhar o andamento de cada atendimento e registrar observacoes internas.

## Criterios de Aceitacao

1. Na central de gestao (dashboard), cada item de "Em Atendimento" e clicavel.
2. Cada item da "Fila" tambem e clicavel.
3. Ao clicar, abre um modal com os detalhes do atendimento:
   - Status (com badge colorido)
   - Assunto
   - Descricao (se houver)
   - Time responsavel
   - Atendente (se atribuido)
   - Prioridade
   - Datas: criacao, atribuicao, finalizacao
4. O modal possui uma textarea "Observacoes adicionais" para inserir notas internas.
5. Ao clicar "Salvar Observacoes", `PATCH /api/atendimentos/{id}/observacoes` e chamado.
6. Mensagem de sucesso exibida apos salvar.
7. Se o atendimento estiver EM_ATENDIMENTO ou EM_FILA, o botao "Finalizar Atendimento" aparece no modal.
8. Ao finalizar pelo modal, o modal fecha e o dashboard atualiza via WebSocket.
9. O modal fecha ao clicar no X ou no overlay.
10. Se o atendimento for finalizado por outro meio e sumir da lista, o modal fecha automaticamente.

## Fluxo de Telas / Endpoints

- Componente: `DetalhesAtendimentoModal` em `presentation/components/`
- `GET /api/atendimentos/{id}` (para buscar dados atualizados, se necessario)
- `PATCH /api/atendimentos/{id}/observacoes` (salvar observacoes)
- `POST /api/atendimentos/{id}/finalizar` (finalizar pelo modal)

## Status

Implementado

## Notas Tecnicas

- O `TimePanel` gerencia o estado `selected` que controla a abertura do modal.
- O `DetalhesAtendimentoModal` recebe `atendimento`, `atendenteNome`, `timeNome`, `onClose`.
- O nome do atendente e resolvido localmente a partir da lista de atendentes do time.
- O campo `observacoes` foi adicionado ao `Atendimento` (domain), `AtendimentoJPAEntity` (infrastructure), e `AtendimentoResponseDTO` (application).
- Endpoint `PATCH /api/atendimentos/{id}/observacoes` adicionado ao `AtendimentoController`.
- O metodo `adicionarObservacoes(String)` foi adicionado ao aggregate `Atendimento`.
- Items com observacoes salvadas mostram um badge "obs" no dashboard.
