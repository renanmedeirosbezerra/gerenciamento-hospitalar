package com.starter.procedimento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

@Builder
public record BuscarProcedimentoResponseDto(
        String codigo,
        String procedimento,
        String prioridade,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
        String horario
) {
}
