package br.com.flowpay.atendimentos.monitoramento.presentation.rest;

import br.com.flowpay.atendimentos.monitoramento.application.dto.DashboardDTO;
import br.com.flowpay.atendimentos.monitoramento.application.service.DashboardApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardApplicationService service;

    public DashboardController(DashboardApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<DashboardDTO> dashboard() {
        return ResponseEntity.ok(service.getDashboard());
    }
}
