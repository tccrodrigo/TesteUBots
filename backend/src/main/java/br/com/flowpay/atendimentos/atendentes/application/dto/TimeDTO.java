package br.com.flowpay.atendimentos.atendentes.application.dto;

import br.com.flowpay.atendimentos.atendentes.domain.valueobject.TipoTime;
import java.util.UUID;

public record TimeDTO(UUID id, String nome, TipoTime tipo) {}
