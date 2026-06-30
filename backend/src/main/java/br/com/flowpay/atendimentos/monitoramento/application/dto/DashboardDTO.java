package br.com.flowpay.atendimentos.monitoramento.application.dto;

import java.util.List;

public record DashboardDTO(
    List<TimePanelDTO> times,
    int totalPendentes,
    int totalEmFila,
    int totalEmAtendimento,
    int totalFinalizados
) {}
