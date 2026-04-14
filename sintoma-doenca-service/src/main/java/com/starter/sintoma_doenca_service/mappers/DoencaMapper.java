package com.starter.sintoma_doenca_service.mappers;

import com.starter.sintoma_doenca_service.dto.DoencaRequestDto;
import com.starter.sintoma_doenca_service.dto.DoencaResponseDto;
import com.starter.sintoma_doenca_service.models.Doenca;
import com.starter.sintoma_doenca_service.models.Procedimento;
import com.starter.sintoma_doenca_service.models.Sintoma;

public class DoencaMapper {
    public static Doenca toEntity(DoencaRequestDto request){
        return Doenca.builder()
                .nome(request.nome())
                .build();
    }

    public static DoencaResponseDto toDto(Doenca doenca){
        return DoencaResponseDto.builder()
                .id(doenca.getId().toString())
                .nome(doenca.getNome())
                .sintomas(doenca.getSintomas()
                        .stream()
                        .map(Sintoma::getNome)
                        .toList())
                .procedimentos(doenca.getProcedimentos()
                        .stream()
                        .map(Procedimento::getNome)
                        .toList())
                .build();
    }
}