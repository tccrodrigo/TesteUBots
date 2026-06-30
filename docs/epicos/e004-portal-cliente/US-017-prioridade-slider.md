# US-017 - PrioridadeSlider com Descricoes

## Epico

[E004 - Portal do Cliente](./README.md)

## Historia

**Como** usuario criando um atendimento
**Quero** selecionar a prioridade em um slider visual de 0 a 5
**Para** entender o impacto da prioridade escolhida na fila de atendimento.

## Criterios de Aceitacao

1. O campo de prioridade e um slider visual (range input) de 0 a 5.
2. Cada nivel tem um label e descricao:
   - 0: Normal - Atendimento na ordem de chegada. Sem urgencia.
   - 1: Baixa - Pode aguardar. Atendido apos os prioritarios.
   - 2: Media - Cliente aguardando. Prioridade sobre normais.
   - 3: Alta - Cliente insatisfeito ou em espera prolongada.
   - 4: Urgente - Risco de churn. Atendimento imediato ao liberar slot.
   - 5: Critico - Reclamacao grave ou prejuizo financeiro. Topo da fila.
3. Um badge dinamico mostra o nivel selecionado com cor (verde → vermelho).
4. Uma barra de progresso com gradiente de cor reflete o nivel.
5. A descricao muda em tempo real conforme o usuario seleciona.
6. Os numeros 0-5 abaixo da barra sao clicaveis.
7. Componente reutilizavel: usado em `CriarAtendimentoModal` e `SolicitarAtendimentoPage`.

## Status

Implementado

## Notas Tecnicas

- Componente: `PrioridadeSlider` em `presentation/components/`.
- Props: `value` (0-5) e `onChange`.
- Array `NIVEIS` define label, descricao e cor por nivel.
- Cor do badge muda de verde (0) para vermelho (5) como temperatura.
