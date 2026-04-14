package com.starter.api_gateway.config;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;


@Component
public class UserInfoGatewayFilter extends AbstractGatewayFilterFactory<UserInfoGatewayFilter.Config> {

    public UserInfoGatewayFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> ReactiveSecurityContextHolder.getContext()
                .map(SecurityContext::getAuthentication)
                .filter(Authentication::isAuthenticated)
                .map(authentication -> {
                    if (authentication instanceof JwtAuthenticationToken jwtAuth) {
                        Jwt jwt = jwtAuth.getToken();

                        String userId = jwt.getClaimAsString("sub");
                        String email = jwt.getClaimAsString("email");
                        String name = jwt.getClaimAsString("name");
                        String cpf = jwt.getClaimAsString("cpf");

                        String roles = authentication.getAuthorities().stream()
                                .map(auth -> auth.getAuthority().replace("ROLE_", ""))
                                .reduce((a, b) -> a + "," + b)
                                .orElse("");

                        return exchange.mutate()
                                .request(r -> r.headers(headers -> {
                                    headers.set("X-User-Id", userId != null ? userId : "");
                                    headers.set("X-User-Email", email != null ? email : "");
                                    headers.set("X-User-Name", name != null ? name : "");
                                    headers.set("X-User-CPF", cpf != null ? cpf : "");
                                    headers.set("X-User-Roles", roles);
                                }))
                                .build();
                    }
                    return exchange;
                })
                .defaultIfEmpty(exchange)
                .flatMap(chain::filter);
    }

    public static class Config {
        // Configurações futuras podem ser adicionadas aqui
    }
}