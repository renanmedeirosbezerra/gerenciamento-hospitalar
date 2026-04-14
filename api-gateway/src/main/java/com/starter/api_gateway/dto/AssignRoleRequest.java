package com.starter.api_gateway.dto;

public record AssignRoleRequest(
        String userId,
        String role
) {}