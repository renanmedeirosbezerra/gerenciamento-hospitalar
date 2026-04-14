package com.starter.clinica_service.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ConsultaResponseDto(
        Long id,
        String pacienteNome,
        String pacienteCpf,
        String especialidade,
        LocalDateTime horarioInicio
) {
}
