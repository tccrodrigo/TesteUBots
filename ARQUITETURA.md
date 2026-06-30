# Arquitetura e Motivacao - FlowPay Atendimentos

> Para contexto de IA/LLM: este arquivo e o ponto de entrada para entender a arquitetura do projeto.
> Para detalhes de implementacao, veja [docs/INDEX.md](docs/INDEX.md). Para requisitos, veja [docs/US.md](docs/US.md).

## Arquitetura Utilizada

### Padrao: Domain-Driven Design (DDD)

O sistema foi construido com DDD puro em ambas as stacks (backend e frontend), seguindo o principio de que o dominio e o coracao do software e nao deve depender de frameworks, bancos de dados ou mecanismos de entrega.

### Backend: Java Spring Boot + H2/SQLite

**3 Bounded Contexts:**

| Context | Tipo | Responsabilidade |
|---------|------|-------------------|
| **Distribuicao** | Core Domain | Logica de negocio: criar atendimento, rotear por assunto, distribuir a atendente livre ou enfileirar, finalizar e reprocessar fila |
| **Atendentes** | Supporting | Gestao de atendentes, times e capacidade maxima (3 simultaneos) |
| **Monitoramento** | Generic | Dashboard agregado, metricas, push via WebSocket |

**4 Camadas por context (Clean Architecture):**

```
Presentation (Controllers REST)
    ↓ usa
Application (Use Cases, DTOs, Application Services)
    ↓ usa
Domain (Entities, Value Objects, Domain Services, Repository interfaces, Domain Events)
    ↑ implementa
Infrastructure (JPA Entities, Mappers, Repository impls, WebSocket, Config)
```

**Regras de dependencia (auditadas e validadas):**
- Domain: zero imports de Spring/JPA/Jakarta. Sem `@Service`, `@Entity`, `@Column`.
- Application: depende apenas de Domain + interfaces de shared (ex: `DomainEventPublisher`).
- Infrastructure: implementa interfaces de Domain. Sem imports de Presentation.
- Presentation: consome Application Services e DTOs.

**Decisoes-chave:**
- JPA entities separadas de domain entities (com Mappers), mantendo o dominio puro.
- `DomainEventPublisher` como interface em `shared/` - application nao conhece Spring WebSocket.
- `DistribuicaoService` (domain service) e uma classe pura, registrada como bean via `DDDBeanConfig` em infrastructure (sem `@Service` no dominio).
- Value Objects imutaveis (Java records): `Capacidade`, `Assunto`, `Prioridade`.
- Aggregate Roots marcados com interface `AggregateRoot`.

### Frontend: React 18 + Vite + React Router

**4 Camadas DDD:**

```
Presentation (Pages, Components)
    ↓ usa
Application (Hooks, Services)
    ↓ usa
Domain (Models, Enums)
    ↑ implementado por
Infrastructure (httpClient, websocketClient)
```

**Estrutura de paginas (React Router):**

| Rota | Pagina | Publico |
|------|--------|---------|
| `/` | redirect → `/solicitar` | - |
| `/solicitar` | Portal do Cliente | Cliente |
| `/dashboard` | Dashboard de Gestao | Gestor |

**Decisoes-chave:**
- Components NAO chamam services diretamente - usam hooks (`useDashboard`, `useAtendimento`).
- Domain models (`Atendimento.js`, `Atendente.js`, `Time.js`, `Metrica.js`) sao classes puras com logica de negocio.
- `TipoTime.fromAssunto()` replica a regra de roteamento no frontend para preview em tempo real.
- WebSocket (STOMP/SockJS) para atualizacoes em tempo real sem polling.

### Infraestrutura: Docker Compose

**2 containers em rede isolada:**

```
testeubots-frontend (nginx:alpine) → serve static + proxy /api,/ws
    → testeubots-backend (eclipse-temurin:17-jre) → Spring Boot JAR
        → embedded SQLite (H2/SQLite) → H2/SQLite
```

## Motivacao das Escolhas

### Por que DDD?

O problema de distribuicao de atendimentos tem regras de negocio complexas (capacidade max 3, fila, reprocessamento, roteamento por assunto). DDD isola essas regras no dominio, tornando-as testaveis sem framework e independentes de mecanismos de entrega. Se amanha trocarmos H2/SQLite por PostgreSQL ou SQL Server, ou REST por GraphQL, o dominio nao muda.

### Por que 3 Bounded Contexts?

A distribuicao (core) tem logica que merece ser isolada. Atendentes (supporting) e dados de suporte que alimentam a distribuicao. Monitoramento (generic) e um read-model que consome eventos dos outros dois - se fosse misturado, criaria acoplamento entre a gestao e o nucleo.

### Por que H2/SQLite?

H2 e usado em desenvolvimento e testes (em memoria, rapido, zero configuracao). SQLite e usado em producao (arquivo unico, sem servidor de banco separado, leve para VPS). Isso elimina a necessidade de um container de banco de dados separado, reduzindo complexidade e consumo de recursos. Hibernate mapeia UUID para o tipo apropriado em cada dialeto automaticamente.

### Por que WebSocket em vez de polling?

O dashboard precisa ser "tempo real". Polling adiciona latencia e carga desnecessaria. STOMP/SockJS e o padrao Spring Boot para push de eventos, e o frontend subscreve no topico `/topic/dashboard` recebendo o `DashboardDTO` completo a cada mudanca.

### Por que React Router com 2 paginas separadas?

O portal do cliente e o dashboard de gestao sao publicos com necessidades completamente diferentes. Misturar numa so pagina criaria uma interface confusa. O cliente so precisa submeter uma solicitacao; o gestor precisa monitorar tudo em tempo real. Separar por rota isola cada experiencia.

### Por que hooks como facade para services?

No DDD do frontend, components sao a camada de presentation. Eles nao devem conhecer details de infraestrutura (axios, endpoints). Hooks encapsulam a logica de aplicacao (chamar services, gerenciar estado, tratar erros), mantendo components limpos e focados em renderizacao.

## Como Referenciar este Projeto em IA/LLM

Ao usar uma IA para trabalhar neste projeto, indique estes arquivos em ordem de prioridade:

| Ordem | Arquivo | Para que serve |
|-------|---------|----------------|
| 1 | **Este arquivo** (`ARQUITETURA.md`) | Visao geral da arquitetura, motivacao, e mapa de referencia |
| 2 | [`docs/INDEX.md`](docs/INDEX.md) | Indice de toda a documentacao (C4, bounded contexts, regras DDD) |
| 3 | [`docs/US.md`](docs/US.md) | Requisitos rastreados (15 user stories, 4 epicos, status de implementacao) |
| 4 | [`docs/PLANO_IMPLEMENTACAO.md`](docs/PLANO_IMPLEMENTACAO.md) | Plano detalhado: modelo de dados, API, algoritmos, cronograma |
| 5 | [`docs/DDD_LAYER_RULES.md`](docs/DDD_LAYER_RULES.md) | Regras de validacao das 4 camadas DDD (o que pode importar o que) |
| 6 | [`docs/C4_COMPONENTS.md`](docs/C4_COMPONENTS.md) | Detalhe componente a componente de cada bounded context |
| 7 | [`skills/`](skills/) | Skills reutilizaveis (deploy, DDD validation, documentacao de US) |

### Prompt sugerido para IA

```
Analise o projeto FlowPay Atendimentos. Comece lendo ARQUITETURA.md para entender
a arquitetura DDD e a motivacao. Depois leia docs/INDEX.md para navegar a documentacao.
Para implementar uma nova feature, consulte docs/US.md para o requisito, e
docs/DDD_LAYER_RULES.md para as regras de camadas. As skills em skills/ podem
ser usadas para deploy e validacao.
```

## Stack Resumo

| Camada | Tecnologia |
|--------|-----------|
| Backend | Java 17, Spring Boot 3.2.5, Spring Data JPA, Spring WebSocket |
| Database | H2 (dev/testes) + SQLite (producao) |
| Frontend | React 18, Vite 5, React Router 7, axios, @stomp/stompjs, sockjs-client |
| Testes | JUnit 5 + Mockito (unit), Spring Boot Test + H2 (integration) |
| Deploy | Docker Compose (2 containers), Nginx reverse proxy |
| Arquitetura | Domain-Driven Design (3 bounded contexts, 4 camadas em cada stack) |
