package br.com.flowpay.atendimentos.distribuicao.domain.entity;

import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.Assunto;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.Prioridade;
import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import br.com.flowpay.atendimentos.shared.AggregateRoot;
import java.time.LocalDateTime;
import java.util.UUID;

public class Atendimento implements AggregateRoot {

    private UUID id;
    private Assunto assunto;
    private String descricao;
    private String observacoes;
    private StatusAtendimento status;
    private UUID timeId;
    private UUID atendenteId;
    private Prioridade prioridade;
    private LocalDateTime createdAt;
    private LocalDateTime assignedAt;
    private LocalDateTime finishedAt;

    public Atendimento(UUID id, Assunto assunto, String descricao, String observacoes,
                       StatusAtendimento status, UUID timeId, UUID atendenteId,
                       Prioridade prioridade, LocalDateTime createdAt,
                       LocalDateTime assignedAt, LocalDateTime finishedAt) {
        this.id = id;
        this.assunto = assunto;
        this.descricao = descricao;
        this.observacoes = observacoes;
        this.status = status;
        this.timeId = timeId;
        this.atendenteId = atendenteId;
        this.prioridade = prioridade;
        this.createdAt = createdAt;
        this.assignedAt = assignedAt;
        this.finishedAt = finishedAt;
    }

    public static Atendimento novo(String assunto, String descricao, int prioridade, UUID timeId) {
        return new Atendimento(
            UUID.randomUUID(),
            new Assunto(assunto),
            descricao,
            null,
            StatusAtendimento.PENDENTE,
            timeId,
            null,
            new Prioridade(prioridade),
            LocalDateTime.now(),
            null,
            null
        );
    }

    public void atribuirA(UUID atendenteId) {
        this.atendenteId = atendenteId;
        this.status = StatusAtendimento.EM_ATENDIMENTO;
        this.assignedAt = LocalDateTime.now();
    }

    public void enfileirar() {
        this.status = StatusAtendimento.EM_FILA;
    }

    public void finalizar() {
        if (this.status == StatusAtendimento.FINALIZADO) {
            throw new IllegalStateException("Atendimento ja finalizado");
        }
        this.status = StatusAtendimento.FINALIZADO;
        this.finishedAt = LocalDateTime.now();
    }

    public void adicionarObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public UUID getId() { return id; }
    public Assunto getAssunto() { return assunto; }
    public String getDescricao() { return descricao; }
    public String getObservacoes() { return observacoes; }
    public StatusAtendimento getStatus() { return status; }
    public UUID getTimeId() { return timeId; }
    public UUID getAtendenteId() { return atendenteId; }
    public Prioridade getPrioridade() { return prioridade; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getAssignedAt() { return assignedAt; }
    public LocalDateTime getFinishedAt() { return finishedAt; }
}
