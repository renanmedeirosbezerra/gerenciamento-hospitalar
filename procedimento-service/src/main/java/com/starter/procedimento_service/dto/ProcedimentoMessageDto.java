package com.starter.procedimento_service.dto;

import com.starter.procedimento_service.models.enums.Evento;
import com.starter.procedimento_service.models.enums.Sexo;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ProcedimentoMessageDto(
        Evento evento,
        Long agendamentoId,
        String pacienteEmail,
        String pacienteNome,
        String pacienteCpf,
        Integer idade,
        Sexo sexo,
        String procedimento,
        LocalDateTime horarioInicio
){
}
