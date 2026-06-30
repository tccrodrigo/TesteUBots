package br.com.flowpay.atendimentos.atendentes.domain.repository;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AtendenteRepository {
    Atendente save(Atendente atendente);
    Optional<Atendente> findById(UUID id);
    List<Atendente> findAll();
    List<Atendente> findByTimeId(UUID timeId);
    List<Atendente> findDisponiveisByTimeId(UUID timeId);
}
