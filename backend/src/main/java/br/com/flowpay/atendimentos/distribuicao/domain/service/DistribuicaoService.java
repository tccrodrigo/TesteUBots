package br.com.flowpay.atendimentos.distribuicao.domain.service;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.repository.AtendenteRepository;
import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import java.util.List;
import java.util.Optional;

/**
 * Domain service: encapsulates the core distribution logic.
 * Tries to assign an attendance to the first available agent of the team.
 * If no agent is available, returns empty so the caller can enqueue.
 */
public class DistribuicaoService {

    private final AtendenteRepository atendenteRepository;

    public DistribuicaoService(AtendenteRepository atendenteRepository) {
        this.atendenteRepository = atendenteRepository;
    }

    public Optional<Atendente> tentarDistribuir(Atendimento atendimento) {
        List<Atendente> disponiveis = atendenteRepository.findDisponiveisByTimeId(atendimento.getTimeId());
        if (disponiveis.isEmpty()) {
            return Optional.empty();
        }
        Atendente atendente = disponiveis.get(0);
        atendente.receberAtendimento();
        atendimento.atribuirA(atendente.getId());
        atendenteRepository.save(atendente);
        return Optional.of(atendente);
    }

    /** Selects the next item from the queue and assigns it to the freed agent. */
    public Optional<Atendente> tentarDistribuir(Atendimento atendimento, Atendente atendenteLivre) {
        if (!atendenteLivre.podeReceberAtendimento()) {
            return Optional.empty();
        }
        atendenteLivre.receberAtendimento();
        atendimento.atribuirA(atendenteLivre.getId());
        atendenteRepository.save(atendenteLivre);
        return Optional.of(atendenteLivre);
    }
}
