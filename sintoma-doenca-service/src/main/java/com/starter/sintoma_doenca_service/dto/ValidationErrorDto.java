package com.starter.sintoma_doenca_service.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Map;

@Builder
public record ValidationErrorDto (
        int status,
        String error,
        String message,
        Map<String, String> errors,
        String path,
        LocalDateTime timestamp
){}
