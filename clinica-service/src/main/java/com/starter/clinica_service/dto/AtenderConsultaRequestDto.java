package com.starter.clinica_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record AtenderConsultaRequestDto(
        @NotBlank(message = "CPF é mandatório")
        String cpf,

        @NotNull(message = "Informar o código da consulta é mandatório")
        Long codigo,

        @NotNull(message = "Informe os sintomas")
        List<String> sintomas

) {}
