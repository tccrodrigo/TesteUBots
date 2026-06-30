package br.com.flowpay.atendimentos.atendentes.domain.entity;

import br.com.flowpay.atendimentos.shared.AggregateRoot;
import br.com.flowpay.atendimentos.atendentes.domain.valueobject.Capacidade;
import java.util.UUID;

public class Atendente implements AggregateRoot {

    private UUID id;
    private String nome;
    private UUID timeId;
    private Capacidade capacidade;
    private boolean ativo;

    public Atendente(UUID id, String nome, UUID timeId, Capacidade capacidade, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.timeId = timeId;
        this.capacidade = capacidade;
        this.ativo = ativo;
    }

    public static Atendente novo(String nome, UUID timeId, int capacidadeMaxima) {
        return new Atendente(UUID.randomUUID(), nome, timeId, Capacidade.de(capacidadeMaxima), true);
    }

    public boolean podeReceberAtendimento() {
        return ativo && capacidade.disponivel();
    }

    public void receberAtendimento() {
        if (!ativo) {
            throw new IllegalStateException("Atendente inativo nao pode receber atendimentos");
        }
        if (capacidade.estaCheia()) {
            throw new IllegalStateException(
                "Atendente " + nome + " esta com capacidade maxima (" + capacidade.maxima() + ")");
        }
        this.capacidade = capacidade.incrementar();
    }

    public void finalizarAtendimento() {
        this.capacidade = capacidade.decrementar();
    }

    public void ativar() { this.ativo = true; }
    public void desativar() { this.ativo = false; }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public UUID getTimeId() { return timeId; }
    public Capacidade getCapacidade() { return capacidade; }
    public boolean isAtivo() { return ativo; }
}
