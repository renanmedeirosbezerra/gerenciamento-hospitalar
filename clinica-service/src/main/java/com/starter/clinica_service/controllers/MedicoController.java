package com.starter.clinica_service.controllers;

import com.starter.clinica_service.dto.ConsultaResponseDto;
import com.starter.clinica_service.dto.MedicoRequestDto;
import com.starter.clinica_service.dto.MedicoResponseDto;
import com.starter.clinica_service.services.MedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/clinica/medicos")
public class MedicoController {
    private final MedicoService medicoService;

    @PostMapping
    public ResponseEntity<MedicoResponseDto> criarMedico(
            @RequestHeader("X-User-Email") String emailHeader,
            @Valid @RequestBody MedicoRequestDto request) {
        MedicoResponseDto response = medicoService.criarMedico(request, emailHeader);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoResponseDto> buscarMedicoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(medicoService.buscarMedicoPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<MedicoResponseDto>> buscarTodosMedicos() {
        return ResponseEntity.ok(medicoService.buscarTodosMedicos());
    }

    @GetMapping("/consultas/{especialidade}")
    public ResponseEntity<List<ConsultaResponseDto>> buscarConsultasPorEspecialidade(@PathVariable String especialidade) {
        return ResponseEntity.ok(medicoService.buscarConsultasPorEspecialidade(especialidade));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicoResponseDto> atualizarMedico(
            @RequestHeader("X-User-Email") String emailHeader,
            @PathVariable Long id,
            @RequestBody MedicoRequestDto request) {
        return ResponseEntity.ok(medicoService.atualizarMedico(id, request, emailHeader));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMedico(@PathVariable Long id) {
        medicoService.deletarMedico(id);
        return ResponseEntity.noContent().build();
    }
}
