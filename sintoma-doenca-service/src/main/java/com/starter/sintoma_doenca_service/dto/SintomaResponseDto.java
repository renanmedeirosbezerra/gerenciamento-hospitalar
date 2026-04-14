package com.starter.sintoma_doenca_service.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record SintomaResponseDto(
        String id,
        String nome,
        String prioridade,
        List<String> doencas
) {
}