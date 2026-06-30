# US-006 - Criar Time

## Epico

[E002 - Gestao de Atendentes e Times](./README.md)

## Historia

**Como** administrador da FlowPay
**Quero** criar times de atendimento classificados por tipo
**Para** que o sistema possa rotear atendimentos pelo assunto corretamente.

## Criterios de Aceitacao

1. `POST /api/times` recebe `{ "nome": string, "tipo": "CARTOES" | "EMPRESTIMOS" | "OUTROS" }`.
2. O `tipo` deve ser um valor valido do enum `TipoTime`.
3. Retorna `201 Created` com o DTO do time.
4. `GET /api/times` lista todos os times com `nome`, `tipo`, e numero de atendentes.
5. Seed automatico: ao iniciar a aplicacao, os 3 times padrao sao criados via `DataSeeder` (se nao existirem).
   - Time Cartoes → tipo CARTOES
   - Time Emprestimos → tipo EMPRESTIMOS
   - Time Outros Assuntos → tipo OUTROS

## Fluxo de Telas / Endpoints

- `POST /api/times`
- `GET /api/times`

## Status

Pendente

## Notas Tecnicas

- Endpoint: `TimeController`
- Use Case: `CriarTimeUseCase`
- Entity `Time` com value object `TipoTime` (enum).
- O `DataSeeder` implementa `ApplicationRunner` ou `CommandLineRunner` no Spring Boot para criar os times no startup.
- O mapeamento assunto → tipo de time e feito por `TipoTime.fromAssunto(String assunto)`.
