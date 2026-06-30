package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import br.com.flowpay.atendimentos.atendentes.domain.entity.Atendente;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.Capacidade;

public class AtendenteMapper {

    public static Atendente toDomain(AtendenteJPAEntity e) {
        if (e == null) return null;
        return new Atendente(
            e.getId(),
            e.getNome(),
            e.getTimeId(),
            new Capacidade(e.getCapacidadeMaxima(), e.getAtendimentosAtivos()),
            e.isAtivo()
        );
    }

    public static AtendenteJPAEntity toJPA(Atendente a) {
        if (a == null) return null;
        return new AtendenteJPAEntity(
            a.getId(),
            a.getNome(),
            a.getTimeId(),
            a.getCapacidade().maxima(),
            a.getCapacidade().atual(),
            a.isAtivo(),
            null
        );
    }
}
