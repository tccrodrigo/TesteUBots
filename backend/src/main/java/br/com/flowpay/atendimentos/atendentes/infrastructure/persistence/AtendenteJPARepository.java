package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface AtendenteJPARepository extends JpaRepository<AtendenteJPAEntity, UUID> {

    List<AtendenteJPAEntity> findByTimeId(UUID timeId);

    @Query("SELECT a FROM AtendenteJPAEntity a WHERE a.timeId = :timeId AND a.ativo = true AND a.atendimentosAtivos < a.capacidadeMaxima ORDER BY a.createdAt ASC")
    List<AtendenteJPAEntity> findDisponiveisByTimeId(@Param("timeId") UUID timeId);
}
