package br.com.flowpay.atendimentos.distribuicao.domain.valueobject;

public record Prioridade(int valor) {
    public Prioridade {
        if (valor < 0) {
            throw new IllegalArgumentException("Prioridade deve ser >= 0");
        }
    }

    public static Prioridade padrao() {
        return new Prioridade(0);
    }
}
