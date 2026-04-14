package com.starter.procedimento_service.dto;

import lombok.Builder;

@Builder
public record PreAgendamentoResponseDto (
        Long agendamentoId,
        String procedimento
){}
