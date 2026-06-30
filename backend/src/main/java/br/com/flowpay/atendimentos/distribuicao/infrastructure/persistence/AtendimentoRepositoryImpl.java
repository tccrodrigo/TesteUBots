package br.com.flowpay.atendimentos.distribuicao.infrastructure.persistence;

import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import br.com.flowpay.atendimentos.distribuicao.domain.repository.AtendimentoRepository;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AtendimentoRepositoryImpl implements AtendimentoRepository {

    private final AtendimentoJPARepository jpaRepository;

    public AtendimentoRepositoryImpl(AtendimentoJPARepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Atendimento save(Atendimento atendimento) {
        AtendimentoJPAEntity entity = AtendimentoMapper.toJPA(atendimento);
        AtendimentoJPAEntity saved = jpaRepository.save(entity);
        return AtendimentoMapper.toDomain(saved);
    }

    @Override
    public Optional<Atendimento> findById(UUID id) {
        return jpaRepository.findById(id).map(AtendimentoMapper::toDomain);
    }

    @Override
    public List<Atendimento> findAll() {
        return jpaRepository.findAll().stream().map(AtendimentoMapper::toDomain).toList();
    }

    @Override
    public List<Atendimento> findByStatus(StatusAtendimento status) {
        return jpaRepository.findByStatus(status).stream().map(AtendimentoMapper::toDomain).toList();
    }

    @Override
    public List<Atendimento> findByTimeId(UUID timeId) {
        return jpaRepository.findByTimeId(timeId).stream().map(AtendimentoMapper::toDomain).toList();
    }

    @Override
    public List<Atendimento> findEmFilaByTimeId(UUID timeId) {
        return jpaRepository.findByTimeIdAndStatus(timeId, StatusAtendimento.EM_FILA)
            .stream()
            .map(AtendimentoMapper::toDomain)
            .toList();
    }
}
