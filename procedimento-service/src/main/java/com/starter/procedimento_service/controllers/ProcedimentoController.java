package com.starter.procedimento_service.controllers;

import com.starter.procedimento_service.dto.ProcedimentoRequestDto;
import com.starter.procedimento_service.dto.ProcedimentoResponseDto;
import com.starter.procedimento_service.service.ProcedimentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/procedimentos/gerenciamento")
public class ProcedimentoController {
    private final ProcedimentoService procedimentoService;

    @PostMapping("/novo_procedimento")
    public ResponseEntity<ProcedimentoResponseDto> criarProcedimento(
            @Valid @RequestBody ProcedimentoRequestDto request){
        ProcedimentoResponseDto response = procedimentoService.criarProcedimento(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProcedimentoResponseDto> buscarProcedimentoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(procedimentoService.buscarProcedimentoPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<ProcedimentoResponseDto>> buscarTodosProcedimentos() {
        return ResponseEntity.ok(procedimentoService.buscarTodosProcedimentos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProcedimentoResponseDto> atualizarProcedimento(
            @PathVariable Long id,
            @RequestBody ProcedimentoRequestDto request) {
        return ResponseEntity.ok(procedimentoService.atualizarProcedimento(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProcedimento(@PathVariable Long id) {
        procedimentoService.deletarProcedimento(id);
        return ResponseEntity.noContent().build();
    }
}
