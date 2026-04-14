package com.starter.procedimento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.starter.procedimento_service.models.enums.Sexo;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record AgendamentoRequestDto(
        Long agendamentoId,
        String pacienteEmail,
        String pacienteNome,
        String pacienteCpf,
        Integer idade,
        Sexo sexo,
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime horarioInicio
) {}
