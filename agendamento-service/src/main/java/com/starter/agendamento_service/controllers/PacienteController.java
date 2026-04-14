package com.starter.agendamento_service.controllers;

import com.starter.agendamento_service.dto.PacienteRequestDto;
import com.starter.agendamento_service.dto.PacienteResponseDto;
import com.starter.agendamento_service.dto.AtualizarPacienteRequestDto;
import com.starter.agendamento_service.services.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/paciente")
public class PacienteController {
    private final PacienteService pacienteService;

    @PostMapping
    public ResponseEntity<PacienteResponseDto> criarPaciente(@Valid @RequestBody PacienteRequestDto request) {
        PacienteResponseDto response = pacienteService.criarPaciente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDto> buscarPacientePorId(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.buscarPacientePorId(id));
    }

    @GetMapping
    public ResponseEntity<List<PacienteResponseDto>> buscarTodosPacientes(
            @RequestHeader("X-User-Roles") String role
    ) {
        return ResponseEntity.ok(pacienteService.buscarTodosPacientes());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponseDto> atualizarPaciente(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarPacienteRequestDto request) {
        return ResponseEntity.ok(pacienteService.atualizarPaciente(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPaciente(@PathVariable Long id) {
        pacienteService.deletarPaciente(id);
        return ResponseEntity.noContent().build();
    }
}
