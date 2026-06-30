package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.repository.AtendenteRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AtendenteRepositoryImpl implements AtendenteRepository {

    private final AtendenteJPARepository jpaRepository;

    public AtendenteRepositoryImpl(AtendenteJPARepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Atendente save(Atendente atendente) {
        AtendenteJPAEntity entity = AtendenteMapper.toJPA(atendente);
        AtendenteJPAEntity existing = jpaRepository.findById(entity.getId()).orElse(null);
        if (existing != null) {
            existing.setAtendimentosAtivos(entity.getAtendimentosAtivos());
            existing.setAtivo(entity.isAtivo());
            existing.setNome(entity.getNome());
            existing.setTimeId(entity.getTimeId());
            existing.setCapacidadeMaxima(entity.getCapacidadeMaxima());
            return AtendenteMapper.toDomain(jpaRepository.save(existing));
        }
        return AtendenteMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Atendente> findById(UUID id) {
        return jpaRepository.findById(id).map(AtendenteMapper::toDomain);
    }

    @Override
    public List<Atendente> findAll() {
        return jpaRepository.findAll().stream().map(AtendenteMapper::toDomain).toList();
    }

    @Override
    public List<Atendente> findByTimeId(UUID timeId) {
        return jpaRepository.findByTimeId(timeId).stream().map(AtendenteMapper::toDomain).toList();
    }

    @Override
    public List<Atendente> findDisponiveisByTimeId(UUID timeId) {
        return jpaRepository.findDisponiveisByTimeId(timeId).stream().map(AtendenteMapper::toDomain).toList();
    }
}
