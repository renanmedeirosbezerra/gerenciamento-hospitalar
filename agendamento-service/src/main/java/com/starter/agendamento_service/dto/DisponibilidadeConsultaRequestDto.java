package com.starter.agendamento_service.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record DisponibilidadeConsultaRequestDto(
        String especialidade,
        String pacienteCpf,
        LocalDateTime horarioInicio
) {
}
