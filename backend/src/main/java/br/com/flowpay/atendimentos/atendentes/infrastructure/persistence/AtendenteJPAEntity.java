package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "atendentes")
public class AtendenteJPAEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "nome", nullable = false, length = 200)
    private String nome;

    @Column(name = "time_id")
    private UUID timeId;

    @Column(name = "capacidade_maxima", nullable = false)
    private int capacidadeMaxima;

    @Column(name = "atendimentos_ativos", nullable = false)
    private int atendimentosAtivos;

    @Column(name = "ativo", nullable = false)
    private boolean ativo;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public AtendenteJPAEntity() {}

    public AtendenteJPAEntity(UUID id, String nome, UUID timeId, int capacidadeMaxima,
                             int atendimentosAtivos, boolean ativo, LocalDateTime createdAt) {
        this.id = id;
        this.nome = nome;
        this.timeId = timeId;
        this.capacidadeMaxima = capacidadeMaxima;
        this.atendimentosAtivos = atendimentosAtivos;
        this.ativo = ativo;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public UUID getTimeId() { return timeId; }
    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public int getAtendimentosAtivos() { return atendimentosAtivos; }
    public boolean isAtivo() { return ativo; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setId(UUID id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setTimeId(UUID timeId) { this.timeId = timeId; }
    public void setCapacidadeMaxima(int capacidadeMaxima) { this.capacidadeMaxima = capacidadeMaxima; }
    public void setAtendimentosAtivos(int atendimentosAtivos) { this.atendimentosAtivos = atendimentosAtivos; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
