package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Time;

public class TimeMapper {

    public static Time toDomain(TimeJPAEntity e) {
        if (e == null) return null;
        return new Time(e.getId(), e.getNome(), e.getTipo());
    }

    public static TimeJPAEntity toJPA(Time t) {
        if (t == null) return null;
        return new TimeJPAEntity(t.getId(), t.getNome(), t.getTipo(), java.time.LocalDateTime.now());
    }
}
