package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface TimeJPARepository extends JpaRepository<TimeJPAEntity, UUID> {
    Optional<TimeJPAEntity> findByTipo(TipoTime tipo);
    boolean existsByTipo(TipoTime tipo);
}
