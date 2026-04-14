package com.starter.procedimento_service.dto;

import com.starter.procedimento_service.models.enums.Evento;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record ProcedimentoClinicMessageDto(
        Long id,
        String nome,
        Evento evento
) {
}