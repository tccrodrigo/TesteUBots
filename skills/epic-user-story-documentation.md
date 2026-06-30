---
name: epic-user-story-documentation
description: >
  Organiza requisitos de produto em épicos e user stories documentados por diretório.
  Cria US.md central, README por épico, arquivos US-XXX.md individuais e rastreia status.
  Use quando: usuário pede para "documentar US", "criar histórias de usuário",
  "organizar épicos", ou antes de iniciar implementação de funcionalidades.
---

# Documentação de Épicos e User Stories

Padrão para documentar requisitos de produto de forma que IAs e desenvolvedores naveguem facilmente.

## Quando Usar

- Usuário pede: "documente as US", "criar histórias de usuário", "organizar épicos"
- Antes de implementar um módulo novo
- Quando é necessário rastrear status de implementação por requisito

## Estrutura

```
docs/
├── US.md                              # Índice central de épicos e US
└── epicos/
    ├── e001-nome-do-epico/
    │   ├── README.md                    # Visão, escopo, regras, links
    │   ├── US-001-nome.md
    │   ├── US-002-nome.md
    │   └── ...
    └── e002-outro-epico/
        └── ...
```

## US.md central

Deve conter:

1. **Objetivo do documento**
2. **Lista de épicos** com link para cada README
3. **Matriz resumo** de US: ID, Nome, Épico, Status, Backend, Frontend, Testes
4. **Convenções**: formato das histórias, critérios de aceitação, status

## README.md do Épico

Template mínimo:

```markdown
# E001 — Nome do Épico

**Épico:** E001  
**Objetivo:** Uma frase do propósito de negócio.

## Escopo

- Funcionalidade 1
- Funcionalidade 2

## Regras

- Regra de negócio 1
- Regra de negócio 2

## User Stories

| ID | Nome | Status |
|----|------|--------|
| US-001 | Nome | Implementado |

## Links

- [Índice de épicos e US](../US.md)
```

## Arquivo US Individual

Template mínimo:

```markdown
# US-001 — Nome da história

## Épico

[E001 — Nome do Épico](./README.md)

## História

**Como** persona  
**Quero** ação  
**Para** benefício.

## Critérios de Aceitação

1. Critério técnico/funcional.
2. Critério técnico/funcional.

## Fluxo de Telas / Endpoints

- `POST /api/...`
- Tela `/caminho`

## Status

✅ Implementado / ⚠️ Parcial / ⏳ Pendente

## Notas Técnicas

- Decisões arquiteturais
- Dependências
- Pitfalls
```

## Status Permitidos

| Status | Significado | Quando usar |
|--------|-------------|-------------|
| ✅ Implementado | Backend + frontend + integração prontos | Feature completa |
| ⚠️ Parcial | Parte pronta, parte pendente | Ex: backend OK, frontend faltando |
| ⏳ Pendente | Ainda não iniciado | Backlog |
| 🧪 Em testes | Implementado, aguardando validação | QA |
| 📝 Especificado | Apenas documentado | Pronto para dev |

## Arquitetura e Documentação Visual

- Crie também um diagrama de arquitetura em `docs/ARQUITETURA.md` e um `index.html` na raiz para overview visual da solução.
- `docs/INDEX.md` deve apontar para `ARQUITETURA.md` e `index.html`.
- `README.md` raiz deve apontar para `docs/ARQUITETURA.md`.

## Convenções de Nomenclatura

- Épicos: `e001`, `e002`, ... (3 dígitos, prefixo `e`)
- User Stories: `US-001`, `US-002`, ...
- Slug do diretório: `e001-nome-do-epico`
- Slug da US: `US-001-nome-descritivo.md`

## Integração com Plano de Implementação

Para cada épico/US, crie um plano em `docs/superpowers/plans/` ou pasta equivalente:

```
docs/superpowers/plans/YYYY-MM-DD-epico-autenticacao.md
```

Link o plano no README do épico e no US.md central.

## Fluxo de Trabalho

1. Identificar funcionalidades e agrupar em épicos.
2. Criar `docs/US.md` com índice.
3. Criar diretório e README para cada épico.
4. Criar arquivo individual para cada US.
5. Durante implementação, atualizar status nas US.
6. Após concluir, garantir que `docs/US.md` reflete estado real.

## Pitfalls

- **Não misture épicos no mesmo diretório.** Cada épico = pasta separada.
- **Não deixe US.md virar um dump sem links.** Cada US deve linkar para o arquivo individual.
- **Atualize o status conforme implementa.** Documentação desatualizada é pior que ausente.
- **Não duplique critérios de aceitação no README do épico e na US.** Mantenha no arquivo da US; no épico use apenas resumo.

## Referências

- `references/epic-readme-template.md` — template copiável para README de épico
- `references/us-template.md` — template copiável para arquivo de US
- `references/us-index-template.md` — template para `docs/US.md`
