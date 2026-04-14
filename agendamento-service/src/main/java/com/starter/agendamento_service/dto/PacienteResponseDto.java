package com.starter.agendamento_service.dto;

import com.starter.agendamento_service.models.enums.Sexo;
import lombok.Builder;

import java.util.List;

@Builder
public record PacienteResponseDto(
        Long id,
        String email,
        String nome,
        String cpf,
        Integer idade,
        Sexo sexo,
        List<Long> procedimentosIds,
        List<Long> consultasIds
) {
}
