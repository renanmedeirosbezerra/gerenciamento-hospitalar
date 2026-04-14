package com.starter.sintoma_doenca_service.dto;

import com.starter.sintoma_doenca_service.models.enums.TipoEvento;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record ProcedimentoClinicMessageDto(
        @NotBlank(message = "ID é obrigatório")
        Long id,

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        TipoEvento evento
) {
}