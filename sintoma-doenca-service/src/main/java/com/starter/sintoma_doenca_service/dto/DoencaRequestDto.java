package com.starter.sintoma_doenca_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record DoencaRequestDto(
        @NotBlank(message = "Nome da doença é obrigatório")
        String nome
) {
}