# Indice de Documentacao - FlowPay Atendimentos

> Ponto de entrada para toda a documentacao do projeto. AI e desenvolvedores comecam aqui.

## Documentacao Principal

| Documento | Descricao |
|-----------|-----------|
| [PLANO_IMPLEMENTACAO.md](./PLANO_IMPLEMENTACAO.md) | Plano mestre de implementacao: objetivo, stack, modelo de dados, API, cronograma, checklist |
| [ARQUITETURA.md](./ARQUITETURA.md) | Diagrama de alto nivel, camadas DDD, fluxo de dados |
| [US.md](./US.md) | Indice central de epicos e user stories com matriz de rastreio |

## Arquitetura DDD (C4)

| Documento | Nivel | Descricao |
|-----------|-------|-----------|
| [C4_CONTEXT.md](./C4_CONTEXT.md) | 1 - System Context | Atores, sistema e sistemas externos |
| [C4_CONTAINERS.md](./C4_CONTAINERS.md) | 2 - Containers | Frontend, Backend, SQL Server, Docker |
| [C4_COMPONENTS.md](./C4_COMPONENTS.md) | 3 - Components | Modulos internos por bounded context e por stack |

## Bounded Contexts

| Documento | Descricao |
|-----------|-----------|
| [BOUNDED_CONTEXTS.md](./BOUNDED_CONTEXTS.md) | Definicao dos 3 contexts, aggregates, events e context map |
| [DDD_LAYER_RULES.md](./DDD_LAYER_RULES.md) | Regras de validacao de camadas (domain, application, infrastructure, presentation) |

## Epicos e User Stories

| Epico | US | Link |
|-------|----|------|
| E001 - Distribuicao de Atendimentos | US-001 a US-004 | [e001-distribuicao-atendimentos](./epicos/e001-distribuicao-atendimentos/README.md) |
| E002 - Gestao de Atendentes e Times | US-005 a US-007 | [e002-gestao-atendentes-times](./epicos/e002-gestao-atendentes-times/README.md) |
| E003 - Dashboard de Monitoramento | US-008 a US-010 | [e003-dashboard-monitoramento](./epicos/e003-dashboard-monitoramento/README.md) |
| E004 - Portal do Cliente | US-011 a US-015 | [e004-portal-cliente](./epicos/e004-portal-cliente/README.md) |

## Resumo da Solucao

```
Gestor → Dashboard React (tempo real via WebSocket)
                    ↕ HTTP + WS
            Backend Spring Boot (DDD - 3 contexts)
                    ↕ JDBC
              SQL Server (4 tabelas)
```

**Paginas:** /solicitar (cliente) | /dashboard (gestor) | React Router

**Stack:** Java 17 + Spring Boot 3.x | SQL Server | React 18 + Vite | Docker Compose

## Ordem de Leitura Recomendada

1. [PLANO_IMPLEMENTACAO.md](./PLANO_IMPLEMENTACAO.md) - visao geral
2. [ARQUITETURA.md](./ARQUITETURA.md) - como os containers se conectam
3. [BOUNDED_CONTEXTS.md](./BOUNDED_CONTEXTS.md) - como o dominio e dividido
4. [US.md](./US.md) - o que precisa ser construido (requisitos)
5. [C4_COMPONENTS.md](./C4_COMPONENTS.md) - detalhe modulo a modulo
