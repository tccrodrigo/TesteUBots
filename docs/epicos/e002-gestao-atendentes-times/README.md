# E002 - Gestao de Atendentes e Times

**Epico:** E002
**Objetivo:** Permitir o cadastro de times de atendimento e atendentes, bem como o controle de capacidade de cada atendente.

## Escopo

- Criar times de atendimento (Cartoes, Emprestimos, Outros Assuntos)
- Cadastrar atendentes vinculados a um time
- Controlar capacidade maxima (3 simultaneos) por atendente
- Ativar/desativar atendentes
- Seed inicial dos 3 times ao subir o banco

## Regras de Negocio

1. Cada time tem um `TipoTime` (CARTOES, EMPRESTIMOS, OUTROS) que define quais assuntos atende.
2. Cada atendente pertence a exatamente um time.
3. Capacidade maxima padrao e 3 atendimentos simultaneos (configuravel por atendente).
4. Atendentes inativos nao recebem novos atendimentos, mas suas atribuicoes ativas nao sao canceladas.
5. Seed: ao iniciar o sistema, os 3 times padrao sao criados se nao existirem.

## User Stories

| ID | Nome | Status |
|----|------|--------|
| US-005 | Cadastrar Atendente | Pendente |
| US-006 | Criar Time | Pendente |
| US-007 | Gerenciar Capacidade de Atendente | Pendente |

## Bounded Context

[Atendentes - Supporting Subdomain](../../BOUNDED_CONTEXTS.md#bc2---atendentes-supporting-subdomain)

## Links

- [Indice de epicos e US](../US.md)
- [Plano de Implementacao](../../PLANO_IMPLEMENTACAO.md)
