# US-016 - Landing Page com Escolha de Acesso

## Epico

[E004 - Portal do Cliente](./README.md)

## Historia

**Como** usuario acessando o sistema
**Quero** ver uma pagina inicial com opcoes claras
**Para** escolher entre solicitar um atendimento ou acessar o dashboard de gestao.

## Criterios de Aceitacao

1. A rota `/` renderiza a LandingPage (nao redireciona mais automaticamente).
2. A pagina exibe o branding FlowPay.
3. Ha dois botoes/cards clicaveis:
   - **Solicitar Atendimento** → leva para `/solicitar`
   - **Dashboard de Gestao** → leva para `/dashboard`
4. Cada opcao tem icone, titulo e descricao.
5. A navegacao e client-side (sem reload).

## Status

Implementado

## Notas Tecnicas

- Componente: `LandingPage` em `presentation/pages/`.
- Usa `Link` do `react-router-dom` para navegacao.
- `App.jsx` rota `/` aponta para `LandingPage` (sem redirect).
