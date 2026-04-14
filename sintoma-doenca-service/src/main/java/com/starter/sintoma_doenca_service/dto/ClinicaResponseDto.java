package com.starter.sintoma_doenca_service.dto;

import com.starter.sintoma_doenca_service.models.enums.Prioridade;
import lombok.Builder;

import java.util.List;

@Builder
public record ClinicaResponseDto(
        List<String> doencasRelacionadas,
        List<Long> procedimentosIds,
        Prioridade prioridade
) {}
