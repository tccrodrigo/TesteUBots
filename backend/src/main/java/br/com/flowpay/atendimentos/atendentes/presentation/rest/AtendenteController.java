package br.com.flowpay.atendimentos.atendentes.presentation.rest;

import br.com.flowpay.atendimentos.atendentes.application.dto.AtendenteDTO;
import br.com.flowpay.atendimentos.atendentes.application.service.AtendenteApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/atendentes")
public class AtendenteController {

    private final AtendenteApplicationService service;

    public AtendenteController(AtendenteApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AtendenteDTO> cadastrar(@RequestBody Map<String, Object> body) {
        String nome = (String) body.get("nome");
        UUID timeId = UUID.fromString((String) body.get("timeId"));
        int capacidade = body.containsKey("capacidadeMaxima") ? (int) body.get("capacidadeMaxima") : 3;
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(nome, timeId, capacidade));
    }

    @GetMapping
    public ResponseEntity<List<AtendenteDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtendenteDTO> buscar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<AtendenteDTO> alterarStatus(@PathVariable UUID id, @RequestBody Map<String, Boolean> body) {
        boolean ativo = body.getOrDefault("ativo", true);
        return ResponseEntity.ok(service.alterarStatus(id, ativo));
    }
}
