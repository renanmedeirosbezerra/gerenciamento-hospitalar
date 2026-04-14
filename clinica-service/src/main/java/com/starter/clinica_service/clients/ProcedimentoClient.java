package com.starter.clinica_service.clients;

import com.starter.clinica_service.dto.PreAgendamentoRequestDto;
import com.starter.clinica_service.dto.PreAgendamentoResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "procedimento-service", url = "${client.url.procedimento}")
public interface ProcedimentoClient {
    @PostMapping("/api/procedimentos/gerarGuia")
    List<PreAgendamentoResponseDto> criarReserva(@RequestBody PreAgendamentoRequestDto request);
}
