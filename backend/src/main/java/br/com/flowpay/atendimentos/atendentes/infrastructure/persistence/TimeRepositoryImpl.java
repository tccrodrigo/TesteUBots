package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Time;
import br.com.flowpay.atendimentos.atendentes.domain.repository.TimeRepository;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TimeRepositoryImpl implements TimeRepository {

    private final TimeJPARepository jpaRepository;

    public TimeRepositoryImpl(TimeJPARepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Time save(Time time) {
        TimeJPAEntity entity = TimeMapper.toJPA(time);
        return TimeMapper.toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Time> findById(UUID id) {
        return jpaRepository.findById(id).map(TimeMapper::toDomain);
    }

    @Override
    public Optional<Time> findByTipo(TipoTime tipo) {
        return jpaRepository.findByTipo(tipo).map(TimeMapper::toDomain);
    }

    @Override
    public List<Time> findAll() {
        return jpaRepository.findAll().stream().map(TimeMapper::toDomain).toList();
    }

    @Override
    public boolean existsByTipo(TipoTime tipo) {
        return jpaRepository.existsByTipo(tipo);
    }
}
