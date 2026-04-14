package com.starter.agendamento_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.starter.agendamento_service.models.enums.Sexo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CadastroProcedimentoRequestDto(
        PacienteDto paciente,

        @NotNull(message = "Horário é mandatório")
        @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime horario,

        @NotBlank(message = "Nome do procedimento desejado é mandatório")
        String procedimento
) {
    public record PacienteDto(
            @NotBlank(message = "Nome é mandatório")
            String nome,

            @NotBlank(message = "cpf é mandatório")
            String cpf,

            @NotNull(message = "Idade é mandatório")
            Integer idade,

            @NotNull(message = "É obrigatório informar o sexo (masculino/feminino/outro")
            Sexo sexo
    ){}
}
