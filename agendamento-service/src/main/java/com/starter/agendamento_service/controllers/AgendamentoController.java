package com.starter.agendamento_service.controllers;

import com.starter.agendamento_service.dto.*;
import com.starter.agendamento_service.services.AgendamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/agendamento")
public class AgendamentoController {
    private final AgendamentoService agendamentoService;

    @PostMapping("/cadastro/consulta")
    public ResponseEntity<AgendamentoSuccessResponseDto> criarConsulta(
            @RequestHeader("X-User-cpf") String cpf,
            @RequestHeader("X-User-Roles") String role,
            @Valid @RequestBody CadastroConsultaRequestDto request) {
        return ResponseEntity.ok(agendamentoService.criarConsulta(request, cpf, role));
    }

    @PostMapping("/cadastro/procedimento")
    public ResponseEntity<AgendamentoSuccessResponseDto> criarProcedimento(
            @RequestHeader("X-User-cpf") String cpf,
            @RequestHeader("X-User-Roles") String role,
            @Valid @RequestBody CadastroProcedimentoRequestDto request) {
        return ResponseEntity.ok(agendamentoService.criarProcedimento(request, cpf, role));
    }

    @PutMapping("/alterar/{id}/consulta")
    public ResponseEntity<AgendamentoSuccessResponseDto> atualizarConsulta(
            @RequestHeader("X-User-cpf") String cpf,
            @RequestHeader("X-User-Roles") String role,
            @PathVariable Long id,
            @Valid @RequestBody AtualizarConsultaRequestDto request) {
        return ResponseEntity.ok(agendamentoService.atualizarConsulta(request, id, cpf, role));
    }

    @PutMapping("/alterar/{id}/procedimento")
    public ResponseEntity<AgendamentoSuccessResponseDto> atualizarProcedimento(
            @RequestHeader("X-User-cpf") String cpf,
            @RequestHeader("X-User-Roles") String role,
            @PathVariable Long id,
            @Valid @RequestBody AtualizarProcedimentoRequestDto request) {
        return ResponseEntity.ok(agendamentoService.atualizarProcedimento(request, id, cpf, role));
    }

    @GetMapping("/pesquisar/{cpf}/consultas")
    public ResponseEntity<List<BuscarConsultaResponseDto>> buscarConsultasPorCpf(@PathVariable String cpf){
        return ResponseEntity.ok(agendamentoService.buscarConsultasPeloCpf(cpf));
    }

    @GetMapping("/pesquisar/{cpf}/procedimentos")
    public ResponseEntity<List<BuscarProcedimentoResponseDto>> buscarProcedimentosPorCpf(@PathVariable String cpf){
        return ResponseEntity.ok(agendamentoService.buscarProcedimentosPorCpf(cpf));
    }

    @DeleteMapping("/deletar/{id}/consulta")
    public ResponseEntity<Void> deletarConsulta(
            @RequestHeader("X-User-cpf") String cpf,
            @RequestHeader("X-User-Roles") String role,
            @PathVariable Long id){
        agendamentoService.deletarConsulta(id, cpf, role);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deletar/{id}/procedimento")
    public ResponseEntity<Void> deletarProcedimento(
            @RequestHeader("X-User-cpf") String cpf,
            @RequestHeader("X-User-Roles") String role,
            @PathVariable Long id){
        agendamentoService.deletarProcedimento(id, cpf, role);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/marcar")
    public ResponseEntity<AgendamentoSuccessResponseDto> marcar(
            @RequestHeader("X-User-cpf") String cpf,
            @Valid @RequestBody MarcarHorarioRequestDto request){
        return ResponseEntity.status(HttpStatus.CREATED).body(agendamentoService.marcarProcedimento(request, cpf));
    }
}
