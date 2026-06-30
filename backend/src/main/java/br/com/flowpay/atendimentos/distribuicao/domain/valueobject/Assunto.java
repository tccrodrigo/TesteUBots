package br.com.flowpay.atendimentos.distribuicao.domain.valueobject;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;

/** Value object wrapping the subject and resolving the target team type. */
public record Assunto(String valor) {

    public Assunto {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Assunto nao pode ser vazio");
        }
    }

    public TipoTime resolverTipoTime() {
        return TipoTime.fromAssunto(valor);
    }
}
