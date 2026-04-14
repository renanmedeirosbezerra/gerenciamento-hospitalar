package com.starter.procedimento_service.controllers;

import com.starter.procedimento_service.dto.*;
import com.starter.procedimento_service.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/procedimentos")
public class AgendamentoController {
    private final AgendamentoService agendamentoService;

    @PostMapping("/disponibilidade")
    public ResponseEntity<AgendamentoProcResponseDto> checarDisponibilidade(@RequestBody DisponibilidadeProcRequestDto request){
        AgendamentoProcResponseDto response = agendamentoService.checarDisponibilidade(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/gerarGuia")
    public ResponseEntity<List<PreAgendamentoResponseDto>> criarReserva(
            @RequestBody PreAgendamentoRequestDto request){
        List<PreAgendamentoResponseDto> response = agendamentoService.criarReserva(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/marcarHorario")
    public ResponseEntity<AgendamentoProcResponseDto> marcarHorario(
            @RequestBody AgendamentoRequestDto request){
        AgendamentoProcResponseDto response = agendamentoService.marcarHorario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgendamentoProcResponseDto> atualizarAgendamento(
            @PathVariable Long id,
            @RequestBody AtualizarProcedimentoRequestDto request) {
        AgendamentoProcResponseDto response = agendamentoService.atualizarAgendamento(id, request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/pesquisar")
    public ResponseEntity<List<BuscarProcedimentoResponseDto>> buscarAgendamentos(@RequestBody List<Long> procedimentoId){
        return ResponseEntity.ok(agendamentoService.buscarAgendamentos(procedimentoId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAgendamento(@PathVariable Long id) {
        agendamentoService.deletarAgendamento(id);
        return ResponseEntity.noContent().build();
    }
}