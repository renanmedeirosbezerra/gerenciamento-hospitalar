package com.starter.sintoma_doenca_service.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record ClinicaRequestDto(
        List<String> sintomas
) {
}
