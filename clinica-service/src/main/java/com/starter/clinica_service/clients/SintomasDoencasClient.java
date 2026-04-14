package com.starter.clinica_service.clients;

import com.starter.clinica_service.dto.ClinicaRequestDto;
import com.starter.clinica_service.dto.ClinicaResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "sintoma-doenca-service", url = "${client.url.sintoma_doenca}")
public interface SintomasDoencasClient {
    @PostMapping("/api/doencas/clinica")
    ClinicaResponseDto buscarPorSintomas(@RequestBody ClinicaRequestDto request);
}
