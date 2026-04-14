package com.starter.procedimento_service.dto;

import lombok.Builder;

@Builder
public record ProcedimentoResponseDto(
        String id,
        String nome,
        String duracaoMinutos,
        String tipoProcedimento,
        String altaComplexidade
) {
}
