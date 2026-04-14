package com.starter.clinica_service.dto;

import com.starter.clinica_service.models.enums.Prioridade;
import lombok.Builder;

import java.util.List;

@Builder
public record PreAgendamentoRequestDto(
        String pacienteCpf,
        List<Long> procedimentosIds,
        Prioridade prioridade,
        String token,
        String medicoEmail
) {
}
