package br.com.flowpay.atendimentos.distribuicao.domain.repository;

import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AtendimentoRepository {
    Atendimento save(Atendimento atendimento);
    Optional<Atendimento> findById(UUID id);
    List<Atendimento> findAll();
    List<Atendimento> findByStatus(StatusAtendimento status);
    List<Atendimento> findByTimeId(UUID timeId);
    List<Atendimento> findEmFilaByTimeId(UUID timeId);
}
