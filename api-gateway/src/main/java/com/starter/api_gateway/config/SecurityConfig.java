package com.starter.api_gateway.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;


@Configuration
@EnableWebFluxSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthConverter jwtAuthConverter;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchange -> exchange
                        .pathMatchers(HttpMethod.GET,"/api/clinica/medicos").authenticated()
                        .pathMatchers("/api/clinica/medicos/**").hasAnyRole("MEDICO", "ADMIN")

                        .pathMatchers(HttpMethod.GET,"/api/auth/**").hasAnyRole("ADMIN")
                        .pathMatchers("/api/auth/users/*/roles").hasAnyRole("ADMIN")

                        .pathMatchers("/api/auth/login", "/api/auth/users").permitAll()

                        .pathMatchers(HttpMethod.GET, "/api/paciente").hasAnyRole("MEDICO", "ADMIN")

                        .pathMatchers(HttpMethod.GET, "/api/procedimentos/gerenciamento").authenticated()
                        .pathMatchers("/api/procedimentos/gerenciamento/**").hasAnyRole("MEDICO", "ADMIN")
                        .anyExchange().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthConverter))
                ).build();
    }
}