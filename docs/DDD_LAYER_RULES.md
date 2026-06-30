# DDD Layer Rules - FlowPay Atendimentos

Regras de validacao baseadas na skill `ddd-architecture-validator`.

## 4 Camadas e Direcao de Dependencias

```
Domain  ←  Application  ←  Infrastructure  ←  Presentation
 (core)    (use cases)     (impls)            (controllers/pages)
```

A flecha indica "depende de". O Domain NAO depende de ninguem.

## Regras por Camada

### Domain (nucleo puro)

| Regra | Status |
|-------|--------|
| Nao importa application, infrastructure ou presentation | OBRIGATORIO |
| Entidades com suffixo Entity ou em `entity/` | OBRIGATORIO |
| Aggregate Roots marcados com interface/pattern `AggregateRoot` | OBRIGATORIO |
| Value Objects sao imutaveis | OBRIGATORIO |
| Repository interfaces (nao implementacoes) em `repository/` | OBRIGATORIO |
| Domain Services em `service/` sem dependencias de framework | OBRIGATORIO |
| Domain Events em `event/` (POJOs/records) | OBRIGATORIO |

### Application

| Regra | Status |
|-------|--------|
| Importa apenas domain | OBRIGATORIO |
| Use Cases isolados em `usecase/` | OBRIGATORIO |
| DTOs em `dto/` (sem logica de negocio) | OBRIGATORIO |
| Application Services orquestram use cases | RECOMENDADO |
| Nao importa infrastructure ou presentation | OBRIGATORIO |

### Infrastructure

| Regra | Status |
|-------|--------|
| Implementa interfaces de domain | OBRIGATORIO |
| JPA entities separadas de domain entities (com mapper) | OBRIGATORIO |
| Mappers convertem domain ↔ JPA | OBRIGATORIO |
| Nao importa presentation | OBRIGATORIO |

### Presentation

| Regra | Status |
|-------|--------|
| Controllers/pages consomem application services | OBRIGATORIO |
| Nao acessa infrastructure diretamente | RECOMENDADO |
| Pode importar application e domain | PERMITIDO |

## Regras Especificas - Backend Java Spring Boot

- JPA `@Entity` anotacoes ficam em `infrastructure/persistence/` (nao em `domain/`).
- Repository interfaces em `domain/repository/`; implementacoes em `infrastructure/persistence/`.
- Domain Events publicados via `ApplicationEventPublisher` na infrastructure, disparados pelo domain service.
- Controllers em `presentation/rest/` usam `@RestController`, consomem application services.

## Regras Especificas - Frontend React

- Components em `presentation/components/` NAO chamam API diretamente.
- Hooks em `application/hooks/` encapsulam logica e chamam services.
- Services em `application/services/` usam `infrastructure/httpClient.js`.
- Domain models em `domain/models/` sao funcoes puras / tipos.
- Enums e tipos em `domain/enums/`.

## Script de Validacao

```bash
# Validar com relatorio visual
node ~/.hermes/skills/software-development/ddd-architecture-validator/scripts/validate-ddd.js . --visual --doc=./docs

# CI/CD strict mode (falha se houver violacoes)
node ~/.hermes/skills/software-development/ddd-architecture-validator/scripts/validate-ddd.js . --strict
```

## Pragmatismos Aceitos (skill DDD)

- Anotacoes JPA em infrastructure (nao em domain) - mappers isolam.
- Value Objects JPA como `@Embeddable` com construtor protegido no-args se necessario.
- Domain Service pode receber repository interface via injecao (nao depende de JPA).
