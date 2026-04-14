package com.starter.procedimento_service.dto;

import com.starter.procedimento_service.models.enums.Prioridade;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record DisponibilidadeProcRequestDto(
        String pacienteCpf,
        String procedimento,
        Prioridade prioridade,
        LocalDateTime horarioInicio
) {
}
