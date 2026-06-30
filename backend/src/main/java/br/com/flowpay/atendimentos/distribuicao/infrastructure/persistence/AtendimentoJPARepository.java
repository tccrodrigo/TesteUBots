package br.com.flowpay.atendimentos.distribuicao.infrastructure.persistence;

import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AtendimentoJPARepository extends JpaRepository<AtendimentoJPAEntity, UUID> {
    List<AtendimentoJPAEntity> findByStatus(StatusAtendimento status);
    List<AtendimentoJPAEntity> findByTimeId(UUID timeId);
    List<AtendimentoJPAEntity> findByTimeIdAndStatus(UUID timeId, StatusAtendimento status);
}
