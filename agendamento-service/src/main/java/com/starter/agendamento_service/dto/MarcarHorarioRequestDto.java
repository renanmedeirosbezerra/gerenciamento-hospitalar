package com.starter.agendamento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record MarcarHorarioRequestDto (
        @NotNull(message = "Código do procedimento gerado é mandatório")
        Long codigo,

        @NotNull(message = "Horário desejado é mandatório")
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime horario
){
}
