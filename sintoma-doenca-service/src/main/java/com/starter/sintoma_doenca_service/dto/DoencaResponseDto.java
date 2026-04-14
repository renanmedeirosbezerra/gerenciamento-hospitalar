package com.starter.sintoma_doenca_service.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record DoencaResponseDto(
        String id,
        String nome,
        List<String> sintomas,
        List<String> procedimentos
) {
}