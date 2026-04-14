package com.starter.sintoma_doenca_service.controllers;


import com.starter.sintoma_doenca_service.dto.SintomaRequestDto;
import com.starter.sintoma_doenca_service.dto.SintomaResponseDto;
import com.starter.sintoma_doenca_service.services.SintomaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sintomas")
@RequiredArgsConstructor
public class SintomaController {
    private final SintomaService sintomaService;

    @PostMapping
    public ResponseEntity<SintomaResponseDto> criarSintoma(@Valid @RequestBody SintomaRequestDto dto) {
        SintomaResponseDto response = sintomaService.criarSintoma(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<SintomaResponseDto>> buscarTodos() {
        return ResponseEntity.ok(sintomaService.buscarTodosSintomas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SintomaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(sintomaService.buscarSintomaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SintomaResponseDto> atualizarSintoma(
            @PathVariable Long id,
            @Valid @RequestBody SintomaRequestDto dto) {
        return ResponseEntity.ok(sintomaService.atualizarSintoma(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarSintoma(@PathVariable Long id) {
        sintomaService.deletarSintoma(id);
        return ResponseEntity.noContent().build();
    }
}