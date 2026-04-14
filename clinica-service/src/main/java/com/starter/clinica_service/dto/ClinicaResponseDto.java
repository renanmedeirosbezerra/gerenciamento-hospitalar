package com.starter.clinica_service.dto;

import com.starter.clinica_service.models.enums.Prioridade;
import lombok.Builder;

import java.util.List;

@Builder
public record ClinicaResponseDto(
        List<String> doencasRelacionadas,
        List<Long> procedimentosIds,
        Prioridade prioridade
) {}
