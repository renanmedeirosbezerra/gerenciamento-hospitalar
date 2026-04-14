package com.starter.procedimento_service.utils;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TokenIntrospectionResponse {

    private boolean active;
    private String scope;
    private String username;

    @JsonProperty("client_id")
    private String clientId;

    private Long exp;
    private Long iat;

    @JsonProperty("token_type")
    private String tokenType;
}
