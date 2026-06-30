package br.com.flowpay.atendimentos.atendentes.application.dto;

import java.util.UUID;

public record AtendenteDTO(
    UUID id,
    String nome,
    UUID timeId,
    int capacidadeMaxima,
    int atendimentosAtivos,
    boolean ativo,
    boolean disponivel
) {
    public static AtendenteDTO from(UUID id, String nome, UUID timeId,
                                     int capacidadeMaxima, int atendimentosAtivos, boolean ativo) {
        return new AtendenteDTO(id, nome, timeId, capacidadeMaxima, atendimentosAtivos,
            ativo, ativo && atendimentosAtivos < capacidadeMaxima);
    }
}
