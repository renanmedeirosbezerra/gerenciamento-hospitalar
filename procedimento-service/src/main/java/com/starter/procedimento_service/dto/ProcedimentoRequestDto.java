package com.starter.procedimento_service.dto;

import com.starter.procedimento_service.models.enums.TipoProcedimento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record ProcedimentoRequestDto(
        @NotBlank(message = "Nome do procedimento é mandatório")
        String nome,

        @NotNull(message = "Tempo de duração médio do procedimento é mandatório")
        Integer duracaoMinutos,

        @NotNull(message = "É necessário informar o tipo de procedimento (CC/LE)")
        TipoProcedimento tipoProcedimento,

        @NotNull(message = "É necessário informar se o procedimento é ou não de alta complexidade")
        boolean altaComplexidade
) {
}
