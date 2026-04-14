package com.starter.agendamento_service.dto;

import com.starter.agendamento_service.models.enums.Sexo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record PacienteRequestDto(
        @NotBlank(message = "Nome é mandatório")
        String nome,

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email deve ser válido")
        String email,

        @NotBlank(message = "cpf é mandatório")
        String cpf,

        @NotNull(message = "Idade é mandatório")
        Integer idade,

        @NotNull(message = "É obrigatório informar o sexo (masculino/feminino/outro")
        Sexo sexo
) {
}
