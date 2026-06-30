package br.com.flowpay.atendimentos.monitoramento.application.dto;

import java.util.List;
import java.util.UUID;

public record FilaSnapshotDTO(UUID timeId, String timeNome, int tamanho, List<String> assuntos) {}
