package com.starter.agendamento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record AtualizarProcedimentoRequestDto(
        @NotBlank(message = "O CPF do paciente é obrigatório")
        String cpf,

        @NotNull(message = "Horário desejado é obrigatório")
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime novoHorario
) {
}
