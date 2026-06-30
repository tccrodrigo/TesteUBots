# US-013 - Navegacao entre Portal e Dashboard

## Epico

[E004 - Portal do Cliente](./README.md)

## Historia

**Como** usuario do sistema
**Quero** navegar entre o portal do cliente e a central de gestao
**Para** que o cliente possa solicitar atendimentos e o gestor possa monitora-los em paginas separadas.

## Criterios de Aceitacao

1. A aplicacao usa `react-router-dom` com as seguintes rotas:
   - `/` → redireciona para `/solicitar`
   - `/solicitar` → portal do cliente (SolicitarAtendimentoPage)
   - `/dashboard` → central de gestao (DashboardPage)
2. O portal do cliente tem um link discreto no rodape ou cabecalho para `/dashboard`.
3. O dashboard de gestao tem um link para `/solicitar`.
4. A navegacao e client-side (sem reload de pagina).
5. O portal do cliente e a pagina inicial por padrao (`/` redireciona para `/solicitar`).

## Fluxo de Telas / Endpoints

- Rotas: `/`, `/solicitar`, `/dashboard`
- Biblioteca: `react-router-dom` (BrowserRouter, Routes, Route, Navigate, Link)

## Status

Implementado

## Notas Tecnicas

- Configurado em `main.jsx` com `<BrowserRouter>`.
- O `App` component define as rotas com `<Routes>` e `<Route>`.
- `<Navigate to="/solicitar" replace />` no path `/` para redirecionamento.
