package br.com.flowpay.atendimentos.atendentes.domain.entity;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import br.com.flowpay.atendimentos.shared.AggregateRoot;
import java.util.UUID;

public class Time implements AggregateRoot {

    private UUID id;
    private String nome;
    private TipoTime tipo;

    public Time(UUID id, String nome, TipoTime tipo) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
    }

    public static Time novo(String nome, TipoTime tipo) {
        return new Time(UUID.randomUUID(), nome, tipo);
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public TipoTime getTipo() { return tipo; }
}
