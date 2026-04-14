package com.starter.sintoma_doenca_service.mappers;

import com.starter.sintoma_doenca_service.dto.SintomaRequestDto;
import com.starter.sintoma_doenca_service.dto.SintomaResponseDto;
import com.starter.sintoma_doenca_service.models.Doenca;
import com.starter.sintoma_doenca_service.models.Sintoma;

public class SintomaMapper {
    public static Sintoma toEntity(SintomaRequestDto request){
        return Sintoma.builder()
                .nome(request.nome())
                .prioridade(request.prioridade())
                .build();
    }

    public static SintomaResponseDto toDto(Sintoma sintoma){
        return SintomaResponseDto.builder()
                .id(sintoma.getId().toString())
                .nome(sintoma.getNome())
                .prioridade(sintoma.getPrioridade().toString())
                .doencas(sintoma.getDoencas().stream().map(Doenca::getNome).toList())
                .build();
    }
}