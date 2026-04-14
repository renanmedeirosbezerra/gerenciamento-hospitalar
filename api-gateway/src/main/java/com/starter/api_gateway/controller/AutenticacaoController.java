package com.starter.api_gateway.controller;

import com.starter.api_gateway.dto.*;
import com.starter.api_gateway.service.AutenticacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AutenticacaoController {
    private final AutenticacaoService autenticacaoService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request
    ) {
        return ResponseEntity.ok(autenticacaoService.login(request));
    }

    @PostMapping("/users")
    public ResponseEntity<KeycloakUserResponseDto> criarUser(
            @RequestBody CreateUserRequest request
    ) {
        KeycloakUserResponseDto response = autenticacaoService.criarUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/users/{id}/roles")
    public ResponseEntity<Void> adicionarRole(
            @PathVariable String id,
            @RequestBody RoleRequestDto request) {
        autenticacaoService.adicionarRole(id, request.role().toString().toUpperCase());
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<KeycloakUserResponseDto> buscarTodosUsuarios() {
        return autenticacaoService.buscarTodosUsuarios();
    }

    @GetMapping("/{id}")
    public KeycloakUserResponseDto buscarPorId(@PathVariable String id) {
        return autenticacaoService.getUserById(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizarUsuario(
            @PathVariable String id,
            @RequestBody UpdateKeycloakUserRequestDto request
    ) {
        autenticacaoService.updateUser(id, request);
    }
}
