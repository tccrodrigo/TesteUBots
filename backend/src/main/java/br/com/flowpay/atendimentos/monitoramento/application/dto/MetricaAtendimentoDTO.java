package br.com.flowpay.atendimentos.monitoramento.application.dto;

public record MetricaAtendimentoDTO(
    int pendentes,
    int emFila,
    int emAtendimento,
    int finalizados,
    int totalAtendentes,
    int atendentesDisponiveis,
    int atendentesOcupados
) {}
