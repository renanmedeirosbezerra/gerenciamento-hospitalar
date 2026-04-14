package com.starter.api_gateway.config;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KeycloakConfig {

    @Bean
    public Keycloak keycloakAdmin(KeycloakProperties props) {
        return KeycloakBuilder.builder()
                .serverUrl(props.getServerUrl())
                .realm("master")
                .username(props.getAdmin().getUsername())
                .password(props.getAdmin().getPassword())
                .clientId("admin-cli")
                .grantType(OAuth2Constants.PASSWORD)
                .build();
    }

}
