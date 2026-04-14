package com.starter.sintoma_doenca_service.dto;

import lombok.Builder;

import java.time.LocalDateTime;


@Builder
public record ErrorResponseDto (
        int status,
        String error,
        String message,
        String path,
        LocalDateTime timestamp
){}
