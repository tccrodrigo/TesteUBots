package br.com.flowpay.atendimentos.atendentes.domain.repository;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Time;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TimeRepository {
    Time save(Time time);
    Optional<Time> findById(UUID id);
    Optional<Time> findByTipo(TipoTime tipo);
    List<Time> findAll();
    boolean existsByTipo(TipoTime tipo);
}
