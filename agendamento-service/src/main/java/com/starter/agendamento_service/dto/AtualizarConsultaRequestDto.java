package com.starter.agendamento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record AtualizarConsultaRequestDto(
        @NotBlank(message = "É obrigatório informar o CPF do paciente")
        String cpf,

        @NotBlank(message = "Especialidade médica desejada é obrigatória")
        String especialidade,

        @NotNull(message = "Horário desejado é obrigatório")
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime novoHorario
) {
}
