package com.starter.agendamento_service.mappers;

import com.starter.agendamento_service.dto.PacienteRequestDto;
import com.starter.agendamento_service.dto.PacienteResponseDto;
import com.starter.agendamento_service.models.Consulta;
import com.starter.agendamento_service.models.Paciente;
import com.starter.agendamento_service.models.Procedimento;

public class PacienteMapper {
    public static Paciente toEntity(PacienteRequestDto request) {
        return Paciente.builder()
                .email(request.email())
                .nome(request.nome())
                .cpf(request.cpf())
                .idade(request.idade())
                .sexo(request.sexo())
                .build();
    }

    public static PacienteResponseDto toDto(Paciente paciente) {
        return PacienteResponseDto.builder()
                .id(paciente.getId())
                .email(paciente.getEmail())
                .nome(paciente.getNome())
                .cpf(paciente.getCpf())
                .idade(paciente.getIdade())
                .sexo(paciente.getSexo())
                .procedimentosIds(paciente.getProcedimentos().stream().map(Procedimento::getProcedimentoId).toList())
                .consultasIds(paciente.getConsultas().stream().map(Consulta::getConsultaId).toList())
                .build();
    }
}
