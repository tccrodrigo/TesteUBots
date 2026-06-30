package br.com.flowpay.atendimentos.distribuicao.application.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record FilaItemDTO(UUID atendimentoId, String assunto, int prioridade, LocalDateTime createdAt) {}
