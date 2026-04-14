package com.starter.sintoma_doenca_service.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record SintomaRequestDto(
        @NotBlank(message = "Nome do sintoma é obrigatório")
        String nome,
        @NotNull(message = "Prioridade do sintoma é obrigatório")
        @Min(value = 1, message = "A prioridade deve ser no mínimo 1")
        @Max(value = 3, message = "A prioridade deve ser no máximo 3")
        Integer prioridade
) {
}