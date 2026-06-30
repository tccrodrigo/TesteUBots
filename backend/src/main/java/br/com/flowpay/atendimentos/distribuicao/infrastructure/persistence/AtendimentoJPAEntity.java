package br.com.flowpay.atendimentos.distribuicao.infrastructure.persistence;

import br.com.flowpay.atendimentos.distribuicao.domain.valueobject.StatusAtendimento;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "atendimentos")
public class AtendimentoJPAEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "assunto", nullable = false, length = 200)
    private String assunto;

    @Column(name = "descricao", length = 4000)
    private String descricao;

    @Column(name = "observacoes", length = 4000)
    private String observacoes;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private StatusAtendimento status;

    @Column(name = "time_id")
    private UUID timeId;

    @Column(name = "atendente_id")
    private UUID atendenteId;

    @Column(name = "prioridade", nullable = false)
    private int prioridade;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;

    public AtendimentoJPAEntity() {}

    public AtendimentoJPAEntity(UUID id, String assunto, String descricao, String observacoes,
                                StatusAtendimento status, UUID timeId, UUID atendenteId,
                                int prioridade, LocalDateTime createdAt, LocalDateTime assignedAt,
                                LocalDateTime finishedAt) {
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

    public UUID getId() { return id; }
    public String getAssunto() { return assunto; }
    public String getDescricao() { return descricao; }
    public String getObservacoes() { return observacoes; }
    public StatusAtendimento getStatus() { return status; }
    public UUID getTimeId() { return timeId; }
    public UUID getAtendenteId() { return atendenteId; }
    public int getPrioridade() { return prioridade; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getAssignedAt() { return assignedAt; }
    public LocalDateTime getFinishedAt() { return finishedAt; }
    public void setId(UUID id) { this.id = id; }
    public void setAssunto(String assunto) { this.assunto = assunto; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public void setStatus(StatusAtendimento status) { this.status = status; }
    public void setTimeId(UUID timeId) { this.timeId = timeId; }
    public void setAtendenteId(UUID atendenteId) { this.atendenteId = atendenteId; }
    public void setPrioridade(int prioridade) { this.prioridade = prioridade; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setAssignedAt(LocalDateTime assignedAt) { this.assignedAt = assignedAt; }
    public void setFinishedAt(LocalDateTime finishedAt) { this.finishedAt = finishedAt; }
}
