package br.com.flowpay.atendimentos.atendentes.domain.valueobject;

/** Immutable value object representing an agent's attendance capacity. */
public record Capacidade(int maxima, int atual) {

    public Capacidade {
        if (maxima < 1) {
            throw new IllegalArgumentException("Capacidade maxima deve ser >= 1");
        }
        if (atual < 0) {
            throw new IllegalArgumentException("Atendimentos ativos nao pode ser negativo");
        }
        if (atual > maxima) {
            throw new IllegalArgumentException(
                "Atendimentos ativos (" + atual + ") excede capacidade maxima (" + maxima + ")");
        }
    }

    public static Capacidade padrao() {
        return new Capacidade(3, 0);
    }

    public static Capacidade de(int maxima) {
        return new Capacidade(maxima, 0);
    }

    public boolean disponivel() {
        return atual < maxima;
    }

    public boolean estaCheia() {
        return atual >= maxima;
    }

    public Capacidade incrementar() {
        return new Capacidade(maxima, atual + 1);
    }

    public Capacidade decrementar() {
        if (atual == 0) {
            return this;
        }
        return new Capacidade(maxima, atual - 1);
    }
}
