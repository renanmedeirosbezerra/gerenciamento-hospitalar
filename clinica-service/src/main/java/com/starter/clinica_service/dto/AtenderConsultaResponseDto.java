package com.starter.clinica_service.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record AtenderConsultaResponseDto(
    String mensagem,
    List<String> doencasRelacionadas,
    List<Procedimentos> procedimentos


) {

    public record Procedimentos(
            String procedimento,
            String codigo
    ){}
}
