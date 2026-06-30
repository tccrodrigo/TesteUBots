package br.com.flowpay.atendimentos.distribuicao.infrastructure.persistence;

import br.com.flowpay.atendimentos.distribuicao.domain.entity.Atendimento;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.Assunto;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.Prioridade;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;

public class AtendimentoMapper {

    public static Atendimento toDomain(AtendimentoJPAEntity e) {
        if (e == null) return null;
        return new Atendimento(
            e.getId(),
            new Assunto(e.getAssunto()),
            e.getDescricao(),
            e.getObservacoes(),
            e.getStatus(),
            e.getTimeId(),
            e.getAtendenteId(),
            new Prioridade(e.getPrioridade()),
            e.getCreatedAt(),
            e.getAssignedAt(),
            e.getFinishedAt()
        );
    }

    public static AtendimentoJPAEntity toJPA(Atendimento a) {
        if (a == null) return null;
        return new AtendimentoJPAEntity(
            a.getId(),
            a.getAssunto().valor(),
            a.getDescricao(),
            a.getObservacoes(),
            a.getStatus(),
            a.getTimeId(),
            a.getAtendenteId(),
            a.getPrioridade().valor(),
            a.getCreatedAt(),
            a.getAssignedAt(),
            a.getFinishedAt()
        );
    }
}
