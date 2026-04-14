package com.starter.clinica_service.dto;

import lombok.Builder;

@Builder
public record MedicoResponseDto(
        String id,
        String nome,
        String especialidade,
        String email
) {
}
