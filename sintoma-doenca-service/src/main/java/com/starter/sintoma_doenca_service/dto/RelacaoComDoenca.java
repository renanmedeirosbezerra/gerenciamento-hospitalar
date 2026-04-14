package com.starter.sintoma_doenca_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record RelacaoComDoenca(
        @NotNull(message = "ID da doença é obrigatório")
        Long doencaId,

        @NotNull(message = "ID do relacionamento é obrigatório")
        Long relacionamentoId
) {
}