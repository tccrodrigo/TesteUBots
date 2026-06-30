package br.com.flowpay.atendimentos.distribuicao.infrastructure.messaging;

import br.com.flowpay.atendimentos.shared.DomainEventPublisher;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

/** Infrastructure implementation of the DomainEventPublisher port. */
@Component
public class WebSocketEventPublisher implements DomainEventPublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketEventPublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void publicarDashboard(Object dashboardDTO) {
        messagingTemplate.convertAndSend("/topic/dashboard", dashboardDTO);
    }
}
