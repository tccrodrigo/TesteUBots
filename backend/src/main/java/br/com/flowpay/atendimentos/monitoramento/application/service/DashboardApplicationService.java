package br.com.flowpay.atendimentos.monitoramento.application.service;

import br.com.flowpay.atendimentos.atendentes.application.dto.AtendenteDTO;
import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.entity.Time;
import br.com.flowpay.atendimentos.atendentes.domain.repository.AtendenteRepository;
import br.com.flowpay.atendimentos.atendentes.domain.repository.TimeRepository;
import br.com.flowpay.atendimentos.distribuicao.application.dto.AtendimentoResponseDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.FilaItemDTO;
import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import br.com.flowpay.atendimentos.distribuicao.domain.repository.AtendimentoRepository;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import br.com.flowpay.atendimentos.monitoramento.application.dto.DashboardDTO;
import br.com.flowpay.atendimentos.monitoramento.application.dto.TimePanelDTO;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class DashboardApplicationService {

    private final TimeRepository timeRepository;
    private final AtendenteRepository atendenteRepository;
    private final AtendimentoRepository atendimentoRepository;

    public DashboardApplicationService(TimeRepository timeRepository,
                                       AtendenteRepository atendenteRepository,
                                       AtendimentoRepository atendimentoRepository) {
        this.timeRepository = timeRepository;
        this.atendenteRepository = atendenteRepository;
        this.atendimentoRepository = atendimentoRepository;
    }

    public DashboardDTO getDashboard() {
        List<Time> times = timeRepository.findAll();
        List<TimePanelDTO> panels = new ArrayList<>();
        int totalPendentes = 0, totalEmFila = 0, totalEmAtendimento = 0, totalFinalizados = 0;

        for (Time time : times) {
            List<Atendente> atendentes = atendenteRepository.findByTimeId(time.getId());
            List<Atendimento> atendimentosDoTime = atendimentoRepository.findByTimeId(time.getId());

            List<AtendenteDTO> atendenteDTOs = atendentes.stream()
                .map(a -> AtendenteDTO.from(a.getId(), a.getNome(), a.getTimeId(),
                    a.getCapacidade().maxima(), a.getCapacidade().atual(), a.isAtivo()))
                .toList();

            List<AtendimentoResponseDTO> ativos = atendimentosDoTime.stream()
                .filter(a -> a.getStatus() == StatusAtendimento.EM_ATENDIMENTO)
                .map(this::toAtendimentoDTO)
                .toList();

            List<FilaItemDTO> fila = atendimentosDoTime.stream()
                .filter(a -> a.getStatus() == StatusAtendimento.EM_FILA)
                .map(a -> new FilaItemDTO(a.getId(), a.getAssunto().valor(), a.getPrioridade().valor(), a.getCreatedAt()))
                .toList();

            int disponiveis = (int) atendentes.stream().filter(Atendente::podeReceberAtendimento).count();

            panels.add(new TimePanelDTO(time.getId(), time.getNome(), time.getTipo(),
                atendenteDTOs, ativos, fila, disponiveis, atendentes.size()));

            totalPendentes += (int) atendimentosDoTime.stream().filter(a -> a.getStatus() == StatusAtendimento.PENDENTE).count();
            totalEmFila += fila.size();
            totalEmAtendimento += ativos.size();
            totalFinalizados += (int) atendimentosDoTime.stream().filter(a -> a.getStatus() == StatusAtendimento.FINALIZADO).count();
        }

        return new DashboardDTO(panels, totalPendentes, totalEmFila, totalEmAtendimento, totalFinalizados);
    }

    private AtendimentoResponseDTO toAtendimentoDTO(Atendimento a) {
        return new AtendimentoResponseDTO(a.getId(), a.getAssunto().valor(), a.getDescricao(),
            a.getObservacoes(), a.getStatus(), a.getTimeId(), a.getAtendenteId(),
            a.getPrioridade().valor(), a.getCreatedAt(), a.getAssignedAt(), a.getFinishedAt());
    }
}
