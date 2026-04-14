package com.starter.agendamento_service.dto;

import lombok.Builder;

@Builder
public record AgendamentoSuccessResponseDto (
        String mensagem,
        String codigo
){
}
