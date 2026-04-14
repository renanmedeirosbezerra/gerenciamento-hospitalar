package com.starter.clinica_service.controllers;

import com.starter.clinica_service.dto.*;
import com.starter.clinica_service.services.ClinicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/clinica/consulta")
public class ClinicaController {
    private final ClinicaService clinicaService;

    @PostMapping("/disponibilidade")
    public ResponseEntity<AgendamentoConsultaRespDto> checarDisponibilidade(
            @RequestBody DisponibilidadeConsultaRequestDto request) {
        return ResponseEntity.ok(clinicaService.checarDisponibilidade(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgendamentoConsultaRespDto> atualizarConsulta(
            @PathVariable Long id,
            @RequestBody AtualizarConsultaRequestDto request) {
        return ResponseEntity.ok(clinicaService.atualizarConsulta(id, request));
    }

    @PostMapping("/pesquisar")
    public ResponseEntity<List<BuscarConsultaResponseDto>> buscarConsultas(@RequestBody List<Long> consultasId){
        return ResponseEntity.ok(clinicaService.buscarConsultas(consultasId));
    }

    @PostMapping("/atenderConsulta")
    public ResponseEntity<AtenderConsultaResponseDto> atenderConsulta(
            @RequestHeader("X-User-cpf") String cpf,
            @RequestHeader("X-User-Roles") String role,
            @RequestHeader("X-Medico-Token") String medicoToken,
            @Valid @RequestBody AtenderConsultaRequestDto request){
        return ResponseEntity.ok(clinicaService.atenderConsulta(request, cpf, role, medicoToken));
    }
}