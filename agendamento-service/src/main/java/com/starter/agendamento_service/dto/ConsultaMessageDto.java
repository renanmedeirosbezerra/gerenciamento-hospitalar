package com.starter.agendamento_service.dto;

import com.starter.agendamento_service.models.enums.Evento;
import com.starter.agendamento_service.models.enums.Sexo;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ConsultaMessageDto(
        Evento evento,
        Long consultaId,
        String pacienteEmail,
        String pacienteNome,
        String pacienteCpf,
        Integer idade,
        Sexo sexo,
        String especialidade,
        LocalDateTime horarioInicio
) {
}
