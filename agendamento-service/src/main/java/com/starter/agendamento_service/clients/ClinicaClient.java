package com.starter.agendamento_service.clients;

import com.starter.agendamento_service.dto.BuscarConsultaResponseDto;
import com.starter.agendamento_service.dto.AtualizarConsultaRequestDto;
import com.starter.agendamento_service.dto.DisponibilidadeConsultaRequestDto;
import com.starter.agendamento_service.dto.AgendamentoConsultaRespDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "clinica-service", url = "${client.url.clinica}")
public interface ClinicaClient {
    @PostMapping("/api/clinica/consulta/disponibilidade")
    AgendamentoConsultaRespDto checarDisponibilidade(@RequestBody DisponibilidadeConsultaRequestDto request);

    @PutMapping("/api/clinica/consulta/{id}")
    AgendamentoConsultaRespDto atualizarConsulta(@PathVariable Long id, @RequestBody AtualizarConsultaRequestDto request);

    @PostMapping("/api/clinica/consulta/pesquisar")
    List<BuscarConsultaResponseDto> buscarConsultas(@RequestBody List<Long> consultasId);
}
