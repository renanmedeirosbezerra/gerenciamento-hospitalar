package com.starter.clinica_service.mappers;

import com.starter.clinica_service.dto.MedicoRequestDto;
import com.starter.clinica_service.dto.MedicoResponseDto;
import com.starter.clinica_service.models.Medico;

public class MedicoMapper {
    public static Medico toEntity(MedicoRequestDto request) {
        return Medico.builder()
                .nome(request.nome())
                .especialidade(request.especialidade())
                .email(request.email())
                .build();
    }

    public static MedicoResponseDto toDto(Medico medico) {
        return MedicoResponseDto.builder()
                .id(medico.getId().toString())
                .nome(medico.getNome())
                .especialidade(medico.getEspecialidade())
                .email(medico.getEmail())
                .build();
    }
}
