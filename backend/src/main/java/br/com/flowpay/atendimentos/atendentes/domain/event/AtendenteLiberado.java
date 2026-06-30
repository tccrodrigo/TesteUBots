package br.com.flowpay.atendimentos.atendentes.domain.event;

import br.com.flowpay.atendimentos.shared.DomainEvent;
import java.util.UUID;

public record AtendenteLiberado(UUID atendenteId, UUID timeId) implements DomainEvent {
}
