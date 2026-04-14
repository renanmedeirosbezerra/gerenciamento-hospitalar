package com.starter.procedimento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record AgendamentoProcResponseDto(
        Long agendamentoId,
        String procedimento,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime horario
){
}
