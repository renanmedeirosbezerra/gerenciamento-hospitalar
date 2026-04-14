package com.starter.procedimento_service.mappers;

import com.starter.procedimento_service.dto.ProcedimentoRequestDto;
import com.starter.procedimento_service.dto.ProcedimentoResponseDto;
import com.starter.procedimento_service.models.Procedimento;

public class ProcedimentoMapper {
    public static Procedimento toEntity(ProcedimentoRequestDto request){
        return Procedimento.builder()
                .nome(request.nome())
                .duracaoMin(request.duracaoMinutos())
                .tipoProcedimento(request.tipoProcedimento())
                .isHighComplexity(request.altaComplexidade())
                .build();
    }

    public static ProcedimentoResponseDto toDto(Procedimento procedimento){
        return ProcedimentoResponseDto.builder()
                .id(procedimento.getId().toString())
                .nome(procedimento.getNome())
                .duracaoMinutos(procedimento.getDuracaoMin().toString())
                .tipoProcedimento(procedimento.getTipoProcedimento().toString())
                .altaComplexidade(String.valueOf(procedimento.isHighComplexity()))
                .build();
    }
}
