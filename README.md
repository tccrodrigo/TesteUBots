# FlowPay - Software de Distribuicao e Monitoramento de Atendimentos

Sistema full-stack para distribuicao e monitoramento de atendimentos da central de relacionamento FlowPay, com arquitetura Domain-Driven Design (DDD).

## Stack

- **Backend:** Java 17 + Spring Boot 3.2.5
- **Banco de Dados:** H2 (dev/testes) + SQLite (producao)
- **Frontend:** React 18 + Vite + React Router
- **Real-time:** WebSocket (STOMP/SockJS)
- **Arquitetura:** Domain-Driven Design (3 Bounded Contexts, 4 camadas em cada stack)

## Como Executar Localmente

### Com Docker Compose

```bash
docker-compose up -d --build
```

Aguardar ~30s para o backend iniciar (H2 em memoria) e fazer o seed dos 3 times.

- Portal do Cliente: http://localhost:5174/solicitar
- Dashboard de Gestao: http://localhost:5174/dashboard
- API: http://localhost:8080/api

### Desenvolvimento

**Backend:**
```bash
cd backend
mvn spring-boot:run
```

**Frontend:**
```bash
cd frontend
npm install
npm run dev
```

## Usabilidade

A aplicacao tem duas paginas separadas com publicos distintos:

### Portal do Cliente (`/solicitar`)

Pagina onde o cliente abre uma solicitacao de atendimento. O sistema classifica automaticamente o assunto e direciona ao time competente.

![Portal do Cliente - Formulario](docs/screenshots/01-portal-solicitar.png)

1. O cliente digita o **Assunto** (obrigatorio). Conforme digita, o sistema mostra em tempo real para qual time a solicitacao sera direcionada:

![Routing Preview](docs/screenshots/02-portal-routing-preview.png)

2. Opcionalmente, o cliente pode preencher **Descricao** (detalhes da solicitacao) e **Prioridade** (maior = atendido primeiro na fila).
3. Ao clicar "Solicitar Atendimento", o sistema cria o atendimento, distribui para um atendente livre (ou enfileira) e mostra uma tela de confirmacao com protocolo, status e time responsavel:

![Confirmacao](docs/screenshots/03-portal-confirmacao.png)

4. O cliente pode fazer uma nova solicitacao ou acessar a Central de Gestao.

### Dashboard de Gestao (`/dashboard`)

Central de monitoramento em tempo real para gestores. Atualiza automaticamente via WebSocket (sem refresh).

![Dashboard de Gestao](docs/screenshots/04-dashboard-gestao.png)

1. **Metricas globais** no topo: Pendentes, Em Fila, Em Atendimento, Finalizados.
2. **Painel por time** (Cartoes, Emprestimos, Outros): mostra atendentes com capacidade (ex: 2/3 livre), atendimentos ativos, e fila.
3. **Criar atendimento rapido**: botao "Novo Atendimento" no cabecalho abre um modal com preview de roteamento:

![Modal Criar Atendimento](docs/screenshots/06-modal-criar-atendimento.png)

4. **Detalhes do atendimento**: clicar em qualquer atendimento ativo ou na fila abre um modal com todos os dados (status, assunto, time, atendente, datas) e permite adicionar observacoes internas:

![Detalhes do Atendimento](docs/screenshots/05-detalhes-atendimento.png)

5. **Finalizar atendimento**: dentro do modal de detalhes ou direto no painel, o botao "Finalizar" libera o atendente e reprocessa a fila automaticamente.
6. **Indicador de tempo real**: mostra se a conexao WebSocket esta ativa (bolinha verde).

## Politica de Distribuicao

| Regra | Descricao |
|-------|-----------|
| Roteamento | Assunto com "cartao" -> Time Cartoes; "emprestimo" -> Time Emprestimos; demais -> Time Outros |
| Capacidade | Cada atendente atende no maximo 3 pessoas simultaneamente |
| Fila | Quando todos os atendentes de um time estao ocupados, o atendimento e enfileirado |
| Reprocessamento | Ao finalizar um atendimento, o proximo da fila e automaticamente atribuido ao atendente livre |

## Endpoints da API

### Atendimentos
| Metodo | Path | Descricao |
|--------|------|-----------|
| POST | `/api/atendimentos` | Criar atendimento (distribui automaticamente) |
| GET | `/api/atendimentos` | Listar atendimentos |
| GET | `/api/atendimentos/{id}` | Detalhar atendimento |
| POST | `/api/atendimentos/{id}/finalizar` | Finalizar atendimento |
| PATCH | `/api/atendimentos/{id}/observacoes` | Adicionar observacoes |

### Atendentes e Times
| Metodo | Path | Descricao |
|--------|------|-----------|
| POST | `/api/atendentes` | Cadastrar atendente |
| GET | `/api/atendentes` | Listar atendentes |
| PATCH | `/api/atendentes/{id}/status` | Ativar/desativar atendente |
| POST | `/api/times` | Criar time |
| GET | `/api/times` | Listar times |

### Dashboard
| Metodo | Path | Descricao |
|--------|------|-----------|
| GET | `/api/dashboard` | Dados agregados para o dashboard |
| WS | `/ws` | WebSocket endpoint (topico: `/topic/dashboard`) |

## Testes

```bash
cd backend
mvn test
```

33 testes: unitarios (domain) + integracao (H2 em memoria).

## Arquitetura DDD

- **3 Bounded Contexts:** Distribuicao (core), Atendentes (supporting), Monitoramento (generic)
- **4 camadas em cada stack:** domain (puro, sem framework), application (use cases), infrastructure (JPA/axios), presentation (controllers/components)
- **Documentacao completa:** ver [docs/INDEX.md](docs/INDEX.md)

## Deploy em Producao

Deploy via Docker Compose na VPS. Ver a skill `Deploy-TesteUBots` para instrucoes completas.

Dominio: `ubots.monteirotech.com.br`

## Arquitetura e Motivacao

Para entender a arquitetura DDD completa, motivacao das escolhas tecnologicas, e como referenciar este projeto em IA/LLM, veja [ARQUITETURA.md](ARQUITETURA.md).

## Skills

As skills utilizadas no desenvolvimento e deploy estao em [skills/](skills/) (sanitizadas, sem credenciais).
