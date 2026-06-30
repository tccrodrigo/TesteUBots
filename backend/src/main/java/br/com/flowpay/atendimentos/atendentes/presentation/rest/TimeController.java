package br.com.flowpay.atendimentos.atendentes.presentation.rest;

import br.com.flowpay.atendimentos.atendentes.application.dto.TimeDTO;
import br.com.flowpay.atendimentos.atendentes.application.service.AtendenteApplicationService;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/times")
public class TimeController {

    private final AtendenteApplicationService service;

    public TimeController(AtendenteApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TimeDTO> criar(@RequestBody Map<String, String> body) {
        String nome = body.get("nome");
        TipoTime tipo = TipoTime.valueOf(body.get("tipo"));
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarTime(nome, tipo));
    }

    @GetMapping
    public ResponseEntity<List<TimeDTO>> listar() {
        return ResponseEntity.ok(service.listarTimes());
    }
}
