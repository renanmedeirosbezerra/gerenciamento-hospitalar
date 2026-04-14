package com.starter.clinica_service.mappers;

import com.starter.clinica_service.dto.DisponibilidadeConsultaRequestDto;
import com.starter.clinica_service.dto.AgendamentoConsultaRespDto;
import com.starter.clinica_service.models.Consulta;
import com.starter.clinica_service.models.Medico;
import com.starter.clinica_service.models.PreConsulta;

public class PreConsultaMapper {
    public static PreConsulta toEntity(DisponibilidadeConsultaRequestDto request, Medico medico) {
        return PreConsulta.builder()
                .pacienteCpf(request.pacienteCpf())
                .medicoId(medico.getId())
                .horarioInicio(request.horarioInicio())
                .build();
    }

    public static AgendamentoConsultaRespDto toDto(PreConsulta preConsulta, Medico medico){
        return AgendamentoConsultaRespDto.builder()
                .consultaId(preConsulta.getConsultaId())
                .especialidade(medico.getEspecialidade())
                .horario(preConsulta.getHorarioInicio())
                .build();
    }

    public static AgendamentoConsultaRespDto toDto(Consulta consulta){
        return AgendamentoConsultaRespDto.builder()
                .consultaId(consulta.getId())
                .especialidade(consulta.getMedico().getEspecialidade())
                .horario(consulta.getHorarioInicio())
                .build();
    }
}
