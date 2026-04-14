package com.starter.api_gateway.dto;

import java.util.List;

public record KeycloakUserResponseDto(
        String id,
        String email,
        String firstName,
        String lastName,
        String cpf,
        List<String> roles
) {}

