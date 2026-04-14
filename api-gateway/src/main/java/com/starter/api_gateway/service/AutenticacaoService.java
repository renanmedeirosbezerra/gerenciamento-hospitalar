package com.starter.api_gateway.service;

import com.starter.api_gateway.dto.CreateUserRequest;
import com.starter.api_gateway.dto.KeycloakUserResponseDto;
import com.starter.api_gateway.dto.LoginRequestDto;
import com.starter.api_gateway.dto.UpdateKeycloakUserRequestDto;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.AccessTokenResponse;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AutenticacaoService {
    @Value("${keycloak.client.secret}")
    private String client_secret;

    @Value("${keycloak.server-url}")
    private String serverUrl;

    @Value("${keycloak.realm}")
    private String realm;

    private final Keycloak keycloak;


    public KeycloakUserResponseDto criarUser(CreateUserRequest request) {

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(request.password());
        credential.setTemporary(false);

        UserRepresentation user = new UserRepresentation();
        user.setUsername(request.email());
        user.setEmail(request.email());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEnabled(true);
        user.setCredentials(List.of(credential));
        user.setAttributes(Map.of(
                "cpf", List.of(request.cpf())
        ));

        Response response = keycloak.realm(realm).users().create(user);

        if (response.getStatus() != 201) {
            throw new RuntimeException("Erro ao criar usuário no Keycloak");
        }

        String userId = response
                .getLocation()
                .getPath()
                .replaceAll(".*/([^/]+)$", "$1");

        UserRepresentation createdUser = keycloak
                .realm(realm)
                .users()
                .get(userId)
                .toRepresentation();

        return toDto(createdUser);
    }

    public void adicionarRole(String userId, String roleName) {

        RealmResource realm = keycloak.realm(this.realm);

        RoleRepresentation role = realm.roles()
                .get(roleName)
                .toRepresentation();

        realm.users()
                .get(userId)
                .roles()
                .realmLevel()
                .add(List.of(role));
    }

    public Map<String, Object> login(LoginRequestDto request) {
        System.out.println(client_secret);
        System.out.println(serverUrl);
        System.out.println(realm);
        Keycloak tokenClient = KeycloakBuilder.builder()
                .serverUrl(serverUrl)
                .realm(realm)
                .clientId("Gerenciamento_Hospitalar_API")
                .grantType(OAuth2Constants.PASSWORD)
                .clientSecret(client_secret)
                .username(request.email())
                .password(request.password())
                .build();

        AccessTokenResponse token = tokenClient.tokenManager().getAccessToken();
        return Map.of(
                "access_token", token.getToken(),
                "expires_in", token.getExpiresIn()
        );
    }

    public List<KeycloakUserResponseDto> buscarTodosUsuarios() {
        return keycloak.realm(realm)
                .users()
                .list()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public KeycloakUserResponseDto getUserById(String userId) {
        UserResource userResource = keycloak.realm(realm)
                .users()
                .get(userId);

        return toDto(userResource.toRepresentation());
    }

    public void updateUser(String userId, UpdateKeycloakUserRequestDto request) {
        UserResource userResource = keycloak.realm(realm)
                .users()
                .get(userId);

        UserRepresentation user = userResource.toRepresentation();

        if (request.email() != null) {
            user.setEmail(request.email());
            user.setUsername(request.email()); // login = email
        }

        if (request.firstName() != null) {
            user.setFirstName(request.firstName());
        }

        if (request.lastName() != null) {
            user.setLastName(request.lastName());
        }

        if (request.cpf() != null) {
            Map<String, List<String>> attributes =
                    Optional.ofNullable(user.getAttributes())
                            .orElse(new HashMap<>());

            attributes.put("cpf", List.of(request.cpf()));
            user.setAttributes(attributes);
        }

        userResource.update(user);
    }

    private KeycloakUserResponseDto toDto(UserRepresentation user) {

        String cpf = null;
        if (user.getAttributes() != null && user.getAttributes().containsKey("cpf")) {
            cpf = user.getAttributes().get("cpf").get(0);
        }

        List<String> roles = getUserRoles(user.getId());

        return new KeycloakUserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),   // firstName
                user.getLastName(),    // lastName
                cpf,
                roles
        );
    }

    private List<String> getUserRoles(String userId) {
        Set<String> BUSINESS_ROLES = Set.of(
                "ADMIN",
                "MEDICO",
                "PACIENTE"
        );

        return keycloak.realm(realm)
                .users()
                .get(userId)
                .roles()
                .realmLevel()
                .listEffective()
                .stream()
                .map(RoleRepresentation::getName)
                .filter(BUSINESS_ROLES::contains)
                .toList();
    }
}
