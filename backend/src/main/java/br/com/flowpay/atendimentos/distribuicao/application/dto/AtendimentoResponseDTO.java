package br.com.flowpay.atendimentos.distribuicao.application.dto;

import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import java.time.LocalDateTime;
import java.util.UUID;

public record AtendimentoResponseDTO(
    UUID id,
    String assunto,
    String descricao,
    String observacoes,
    StatusAtendimento status,
    UUID timeId,
    UUID atendenteId,
    int prioridade,
    LocalDateTime createdAt,
    LocalDateTime assignedAt,
    LocalDateTime finishedAt
) {}
