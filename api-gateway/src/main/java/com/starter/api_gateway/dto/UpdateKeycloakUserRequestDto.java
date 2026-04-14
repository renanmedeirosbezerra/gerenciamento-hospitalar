package com.starter.api_gateway.dto;

public record UpdateKeycloakUserRequestDto(
        String firstName,
        String lastName,
        String cpf,
        String email
) {}
