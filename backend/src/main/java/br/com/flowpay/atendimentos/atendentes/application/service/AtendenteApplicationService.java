package br.com.flowpay.atendimentos.atendentes.application.service;

import br.com.flowpay.atendimentos.atendentes.application.dto.AtendenteDTO;
import br.com.flowpay.atendimentos.atendentes.application.dto.TimeDTO;
import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.entity.Time;
import br.com.flowpay.atendimentos.atendentes.domain.repository.AtendenteRepository;
import br.com.flowpay.atendimentos.atendentes.domain.repository.TimeRepository;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class AtendenteApplicationService {

    private final AtendenteRepository atendenteRepository;
    private final TimeRepository timeRepository;

    public AtendenteApplicationService(AtendenteRepository atendenteRepository,
                                        TimeRepository timeRepository) {
        this.atendenteRepository = atendenteRepository;
        this.timeRepository = timeRepository;
    }

    public AtendenteDTO cadastrar(String nome, UUID timeId, int capacidadeMaxima) {
        if (!timeRepository.findById(timeId).isPresent()) {
            throw new IllegalArgumentException("Time nao encontrado: " + timeId);
        }
        if (capacidadeMaxima < 1) {
            throw new IllegalArgumentException("Capacidade maxima deve ser >= 1");
        }
        Atendente atendente = Atendente.novo(nome, timeId, capacidadeMaxima);
        Atendente salvo = atendenteRepository.save(atendente);
        return toDTO(salvo);
    }

    public AtendenteDTO alterarStatus(UUID id, boolean ativo) {
        Atendente atendente = atendenteRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Atendente nao encontrado: " + id));
        if (ativo) atendente.ativar(); else atendente.desativar();
        Atendente salvo = atendenteRepository.save(atendente);
        return toDTO(salvo);
    }

    public List<AtendenteDTO> listarTodos() {
        return atendenteRepository.findAll().stream().map(this::toDTO).toList();
    }

    public AtendenteDTO buscarPorId(UUID id) {
        return atendenteRepository.findById(id).map(this::toDTO)
            .orElseThrow(() -> new IllegalArgumentException("Atendente nao encontrado: " + id));
    }

    public TimeDTO criarTime(String nome, TipoTime tipo) {
        Time time = Time.novo(nome, tipo);
        Time salvo = timeRepository.save(time);
        return new TimeDTO(salvo.getId(), salvo.getNome(), salvo.getTipo());
    }

    public List<TimeDTO> listarTimes() {
        return timeRepository.findAll().stream()
            .map(t -> new TimeDTO(t.getId(), t.getNome(), t.getTipo())).toList();
    }

    private AtendenteDTO toDTO(Atendente a) {
        return AtendenteDTO.from(a.getId(), a.getNome(), a.getTimeId(),
            a.getCapacidade().maxima(), a.getCapacidade().atual(), a.isAtivo());
    }
}
