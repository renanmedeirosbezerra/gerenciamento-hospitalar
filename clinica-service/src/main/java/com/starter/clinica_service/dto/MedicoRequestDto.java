package com.starter.clinica_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record MedicoRequestDto(
        @NotBlank(message = "Nome é mandatório")
        String nome,

        @NotBlank(message = "Especialidade é mandatório")
        String especialidade,

        @NotBlank(message = "Email utilizado no cadastro de usuário obrigatório")
        @Email(message = "Email deve ser válido")
        String email
) {
}
