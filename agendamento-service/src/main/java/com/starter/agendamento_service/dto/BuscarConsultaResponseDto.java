package com.starter.agendamento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.util.List;

@Builder
public record BuscarConsultaResponseDto(
        String codigo,
        String medico,
        String horario
) {}