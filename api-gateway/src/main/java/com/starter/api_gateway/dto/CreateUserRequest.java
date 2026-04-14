package com.starter.api_gateway.dto;

public record CreateUserRequest(
        String email,
        String firstName,
        String lastName,
        String cpf,
        String password
) {}
