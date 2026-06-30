package br.com.flowpay.atendimentos.distribuicao.application.dto;

import jakarta.validation.constraints.NotBlank;

public class CriarAtendimentoDTO {
    @NotBlank(message = "Assunto e obrigatorio")
    private String assunto;
    private String descricao;
    private Integer prioridade = 0;

    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Integer getPrioridade() { return prioridade; }
    public void setPrioridade(Integer prioridade) { this.prioridade = prioridade; }
}
