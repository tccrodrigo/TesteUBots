package br.com.flowpay.atendimentos.monitoramento.application.dto;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import br.com.flowpay.atendimentos.atendentes.application.dto.AtendenteDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.AtendimentoResponseDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.FilaItemDTO;
import java.util.List;
import java.util.UUID;

public record TimePanelDTO(
    UUID id,
    String nome,
    TipoTime tipo,
    List<AtendenteDTO> atendentes,
    List<AtendimentoResponseDTO> atendimentosAtivos,
    List<FilaItemDTO> fila,
    int atendentesDisponiveis,
    int totalAtendentes
) {}
