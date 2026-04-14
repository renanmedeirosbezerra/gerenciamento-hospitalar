package com.starter.agendamento_service.clients;

import com.starter.agendamento_service.dto.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "procedimento-service", url = "${client.url.procedimento}")
public interface ProcedimentoClient {
    @PostMapping("/api/procedimentos/disponibilidade")
    AgendamentoProcResponseDto checarDisponibilidade(@RequestBody DisponibilidadeProcRequestDto requestDto);

    @PutMapping("/api/procedimentos/{id}")
    AgendamentoProcResponseDto atualizarAgendamento(@PathVariable Long id, @RequestBody AtualizarProcedimentoRequestDto request);

    @PostMapping("/api/procedimentos/pesquisar")
    List<BuscarProcedimentoResponseDto> buscarAgendamentos(@RequestBody List<Long> agendamentosId);

    @PostMapping("/api/procedimentos/marcarHorario")
    AgendamentoProcResponseDto marcarHorario(@RequestBody AgendamentoRequestDto request);
}
