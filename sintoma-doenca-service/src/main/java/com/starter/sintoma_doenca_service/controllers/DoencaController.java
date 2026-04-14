package com.starter.sintoma_doenca_service.controllers;

import com.starter.sintoma_doenca_service.dto.*;
import com.starter.sintoma_doenca_service.services.DoencaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doencas")
@RequiredArgsConstructor
public class DoencaController {
    private final DoencaService doencaService;

    @PostMapping
    public ResponseEntity<DoencaResponseDto> criarDoenca(@Valid @RequestBody DoencaRequestDto request) {
        DoencaResponseDto response = doencaService.criarDoenca(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DoencaResponseDto>> buscarTodos() {
        return ResponseEntity.ok(doencaService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoencaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(doencaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoencaResponseDto> atualizarDoenca(
            @PathVariable Long id,
            @Valid @RequestBody DoencaRequestDto request) {
        return ResponseEntity.ok(doencaService.atualizarDoenca(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarDoenca(@PathVariable Long id) {
        doencaService.deletarDoenca(id);
        return ResponseEntity.noContent().build();
    }

    // Relacionamentos com Sintomas
    @PostMapping("/sintomas")
    public ResponseEntity<DoencaResponseDto> relacionarSintoma(@Valid @RequestBody RelacaoComDoenca request) {
        return ResponseEntity.ok(doencaService.relacionarSintoma(request.doencaId(), request.relacionamentoId()));
    }

    @DeleteMapping("/sintomas")
    public ResponseEntity<DoencaResponseDto> removerSistoma(@Valid @RequestBody RelacaoComDoenca request) {
        return ResponseEntity.ok(doencaService.removerSintoma(request.doencaId(), request.relacionamentoId()));
    }

    @PostMapping("/procedimentos")
    public ResponseEntity<DoencaResponseDto> relacionarProcedimento(@Valid @RequestBody RelacaoComDoenca request) {
        return ResponseEntity.ok(doencaService.relacionarProcedimento(request.doencaId(), request.relacionamentoId()));
    }

    @DeleteMapping("/procedimentos")
    public ResponseEntity<DoencaResponseDto> removerProcedimento(@Valid @RequestBody RelacaoComDoenca request) {
        return ResponseEntity.ok(doencaService.removerProcedimento(request.doencaId(), request.relacionamentoId()));
    }

    @PostMapping("/clinica")
    public ResponseEntity<ClinicaResponseDto> buscarPorSintomas(@RequestBody ClinicaRequestDto request) {
        return ResponseEntity.ok(doencaService.buscarPorSintomas(request));
    }
}