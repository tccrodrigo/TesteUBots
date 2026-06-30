package br.com.flowpay.atendimentos.atendentes.infrastructure.persistence;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "times")
public class TimeJPAEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 50)
    private TipoTime tipo;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public TimeJPAEntity() {}

    public TimeJPAEntity(UUID id, String nome, TipoTime tipo, LocalDateTime createdAt) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public TipoTime getTipo() { return tipo; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setId(UUID id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setTipo(TipoTime tipo) { this.tipo = tipo; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
