package br.com.flowpay.atendimentos.shared;

/**
 * Port (interface) for publishing domain events out of the application layer.
 * Lives in shared so both application and infrastructure can reference it
 * without the application layer importing infrastructure directly.
 */
public interface DomainEventPublisher {
    void publicarDashboard(Object dashboardDTO);
}
