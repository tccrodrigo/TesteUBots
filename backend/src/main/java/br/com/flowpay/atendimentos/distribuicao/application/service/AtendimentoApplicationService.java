package br.com.flowpay.atendimentos.distribuicao.application.service;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.entity.Time;
import br.com.flowpay.atendimentos.atendentes.domain.repository.AtendenteRepository;
import br.com.flowpay.atendimentos.atendentes.domain.repository.TimeRepository;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import br.com.flowpay.atendimentos.distribuicao.application.dto.AtendimentoResponseDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.CriarAtendimentoDTO;
import br.com.flowpay.atendimentos.distribuicao.application.dto.FilaItemDTO;
import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import br.com.flowpay.atendimentos.distribuicao.domain.repository.AtendimentoRepository;
import br.com.flowpay.atendimentos.distribuicao.domain.service.DistribuicaoService;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import br.com.flowpay.atendimentos.shared.DomainEventPublisher;
import br.com.flowpay.atendimentos.monitoramento.application.service.DashboardApplicationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AtendimentoApplicationService {

    private final AtendimentoRepository atendimentoRepository;
    private final AtendenteRepository atendanteRepository;
    private final TimeRepository timeRepository;
    private final DistribuicaoService distribuicaoService;
    private final DomainEventPublisher eventPublisher;
    private final DashboardApplicationService dashboardService;

    public AtendimentoApplicationService(AtendimentoRepository atendimentoRepository,
                                         AtendenteRepository atendanteRepository,
                                         TimeRepository timeRepository,
                                         DistribuicaoService distribuicaoService,
                                         DomainEventPublisher eventPublisher,
                                         DashboardApplicationService dashboardService) {
        this.atendimentoRepository = atendimentoRepository;
        this.atendanteRepository = atendanteRepository;
        this.timeRepository = timeRepository;
        this.distribuicaoService = distribuicaoService;
        this.eventPublisher = eventPublisher;
        this.dashboardService = dashboardService;
    }

    @Transactional
    public AtendimentoResponseDTO criar(CriarAtendimentoDTO dto) {
        TipoTime tipo = TipoTime.fromAssunto(dto.getAssunto());
        Time time = timeRepository.findByTipo(tipo)
            .orElseThrow(() -> new IllegalStateException("Time nao encontrado para tipo: " + tipo));

        int prioridade = dto.getPrioridade() != null ? dto.getPrioridade() : 0;
        Atendimento atendimento = Atendimento.novo(dto.getAssunto(), dto.getDescricao(), prioridade, time.getId());
        atendimento = atendimentoRepository.save(atendimento);

        Optional<Atendente> atribuido = distribuicaoService.tentarDistribuir(atendimento);
        if (atribuido.isEmpty()) {
            atendimento.enfileirar();
        }
        atendimento = atendimentoRepository.save(atendimento);

        notificarDashboard();
        return toDTO(atendimento);
    }

    @Transactional
    public AtendimentoResponseDTO finalizar(UUID atendimentoId) {
        Atendimento atendimento = atendimentoRepository.findById(atendimentoId)
            .orElseThrow(() -> new IllegalArgumentException("Atendimento nao encontrado: " + atendimentoId));

        if (atendimento.getStatus() == StatusAtendimento.FINALIZADO) {
            throw new IllegalStateException("Atendimento ja finalizado");
        }

        UUID atendenteId = atendimento.getAtendenteId();
        atendimento.finalizar();
        atendimento = atendimentoRepository.save(atendimento);

        if (atendenteId != null) {
            Atendente atendente = atendanteRepository.findById(atendenteId).orElse(null);
            if (atendente != null) {
                atendente.finalizarAtendimento();
                atendanteRepository.save(atendente);
                reprocessarFila(atendente.getTimeId(), atendente);
            }
        }

        notificarDashboard();
        return toDTO(atendimento);
    }

    @Transactional
    public AtendimentoResponseDTO adicionarObservacoes(UUID atendimentoId, String observacoes) {
        Atendimento atendimento = atendimentoRepository.findById(atendimentoId)
            .orElseThrow(() -> new IllegalArgumentException("Atendimento nao encontrado: " + atendimentoId));
        atendimento.adicionarObservacoes(observacoes);
        atendimento = atendimentoRepository.save(atendimento);
        notificarDashboard();
        return toDTO(atendimento);
    }

    private void reprocessarFila(UUID timeId, Atendente atendenteLivre) {
        List<Atendimento> fila = atendimentoRepository.findEmFilaByTimeId(timeId);
        for (Atendimento proximo : fila) {
            if (!atendenteLivre.podeReceberAtendimento()) break;
            Optional<Atendente> atribuido = distribuicaoService.tentarDistribuir(proximo, atendenteLivre);
            if (atribuido.isPresent()) {
                atendimentoRepository.save(proximo);
            }
        }
    }

    public List<AtendimentoResponseDTO> listarTodos() {
        return atendimentoRepository.findAll().stream().map(this::toDTO).toList();
    }

    public AtendimentoResponseDTO buscarPorId(UUID id) {
        return atendimentoRepository.findById(id).map(this::toDTO)
            .orElseThrow(() -> new IllegalArgumentException("Atendimento nao encontrado: " + id));
    }

    public List<FilaItemDTO> obterFila(UUID timeId) {
        return atendimentoRepository.findEmFilaByTimeId(timeId).stream()
            .map(a -> new FilaItemDTO(a.getId(), a.getAssunto().valor(), a.getPrioridade().valor(), a.getCreatedAt()))
            .toList();
    }

    private void notificarDashboard() {
        eventPublisher.publicarDashboard(dashboardService.getDashboard());
    }

    private AtendimentoResponseDTO toDTO(Atendimento a) {
        return new AtendimentoResponseDTO(a.getId(), a.getAssunto().valor(), a.getDescricao(),
            a.getObservacoes(), a.getStatus(), a.getTimeId(), a.getAtendenteId(),
            a.getPrioridade().valor(), a.getCreatedAt(), a.getAssignedAt(), a.getFinishedAt());
    }
}
