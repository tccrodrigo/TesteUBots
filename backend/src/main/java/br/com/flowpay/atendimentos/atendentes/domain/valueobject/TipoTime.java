package br.com.flowpay.atendimentos.atendentes.domain.valueobject;

public enum TipoTime {
    CARTOES("Cartoes"),
    EMPRESTIMOS("Emprestimos"),
    OUTROS("Outros Assuntos");

    private final String nome;

    TipoTime(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public static TipoTime fromAssunto(String assunto) {
        if (assunto == null || assunto.isBlank()) {
            return OUTROS;
        }
        String lower = assunto.toLowerCase();
        if (lower.contains("cartao")) {
            return CARTOES;
        }
        if (lower.contains("emprestimo")) {
            return EMPRESTIMOS;
        }
        return OUTROS;
    }
}
