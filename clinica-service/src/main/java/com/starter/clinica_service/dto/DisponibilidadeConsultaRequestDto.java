package com.starter.clinica_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record DisponibilidadeConsultaRequestDto(
        String especialidade,
        String pacienteCpf,
        LocalDateTime horarioInicio
) {
}
