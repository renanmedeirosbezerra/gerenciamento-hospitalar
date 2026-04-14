package com.starter.api_gateway.dto;

public record LoginRequestDto(
        String email,
        String password
) {
}
