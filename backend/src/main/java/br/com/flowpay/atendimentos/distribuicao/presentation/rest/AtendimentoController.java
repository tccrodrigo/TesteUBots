package br.com.flowpay.atendimentos.distribuicao.presentation.rest;

import br.com.flowpay.atendimentos.distribuicao.application.dto.AtendimentoResponseDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.CriarAtendimentoDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.FilaItemDTO;
import br.com.flowpay.atendimentos.distribuicao.application.service.AtendimentoApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/atendimentos")
public class AtendimentoController {

    private final AtendimentoApplicationService service;

    public AtendimentoController(AtendimentoApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AtendimentoResponseDTO> criar(@Valid @RequestBody CriarAtendimentoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @GetMapping
    public ResponseEntity<List<AtendimentoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtendimentoResponseDTO> buscar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping("/{id}/finalizar")
    public ResponseEntity<AtendimentoResponseDTO> finalizar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.finalizar(id));
    }

    @PatchMapping("/{id}/observacoes")
    public ResponseEntity<AtendimentoResponseDTO> adicionarObservacoes(
            @PathVariable UUID id, @RequestBody Map<String, String> body) {
        String observacoes = body.getOrDefault("observacoes", "");
        return ResponseEntity.ok(service.adicionarObservacoes(id, observacoes));
    }
}
