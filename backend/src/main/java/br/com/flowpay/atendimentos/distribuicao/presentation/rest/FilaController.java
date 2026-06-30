package br.com.flowpay.atendimentos.distribuicao.presentation.rest;

import br.com.flowpay.atendimentos.distribuicao.application.dto.FilaItemDTO;
import br.com.flowpay.atendimentos.distribuicao.application.service.AtendimentoApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/filas")
public class FilaController {

    private final AtendimentoApplicationService service;

    public FilaController(AtendimentoApplicationService service) {
        this.service = service;
    }

    @GetMapping("/{timeId}")
    public ResponseEntity<List<FilaItemDTO>> obterFila(@PathVariable UUID timeId) {
        return ResponseEntity.ok(service.obterFila(timeId));
    }
}
