package br.com.flowpay.atendimentos.distribuicao.domain.event;

import br.com.flowpay.atendimentos.shared.DomainEvent;
import java.util.UUID;

public record AtendimentoEnfileirado(UUID atendimentoId, UUID timeId) implements DomainEvent {}
