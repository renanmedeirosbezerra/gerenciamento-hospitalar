package com.starter.procedimento_service.mappers;

import com.starter.procedimento_service.dto.DisponibilidadeProcRequestDto;
import com.starter.procedimento_service.dto.AgendamentoProcResponseDto;
import com.starter.procedimento_service.dto.PreAgendamentoRequestDto;
import com.starter.procedimento_service.dto.PreAgendamentoResponseDto;
import com.starter.procedimento_service.models.Agendamento;
import com.starter.procedimento_service.models.PreAgendamento;
import com.starter.procedimento_service.models.Procedimento;

public class PreAgendamentoMapper {
    public static PreAgendamento toEntity(DisponibilidadeProcRequestDto request, Procedimento procedimento){
        return PreAgendamento.builder()
                .procedimentoId(procedimento.getId())
                .procedimentoNome(procedimento.getNome())
                .pacienteCpf(request.pacienteCpf())
                .prioridade(request.prioridade())
                .horarioInicio(request.horarioInicio())
                .build();
    }

    public static PreAgendamento toEntity(PreAgendamentoRequestDto request, Procedimento procedimento){
        return PreAgendamento.builder()
                .procedimentoId(procedimento.getId())
                .procedimentoNome(procedimento.getNome())
                .pacienteCpf(request.pacienteCpf())
                .prioridade(request.prioridade())
                .build();
    }

    public static AgendamentoProcResponseDto toDto(PreAgendamento preAgendamento, Procedimento procedimento){
        return AgendamentoProcResponseDto.builder()
                .agendamentoId(preAgendamento.getAgendamentoId())
                .procedimento(procedimento.getNome())
                .horario(preAgendamento.getHorarioInicio())
                .build();
    }

    public static AgendamentoProcResponseDto toDto(Agendamento agendamento){
        return AgendamentoProcResponseDto.builder()
                .agendamentoId(agendamento.getId())
                .procedimento(agendamento.getProcedimento().getNome())
                .horario(agendamento.getHorarioInicio())
                .build();
    }

    public static PreAgendamentoResponseDto toDto(PreAgendamento preAgendamento){
        return PreAgendamentoResponseDto.builder()
                .agendamentoId(preAgendamento.getAgendamentoId())
                .procedimento(preAgendamento.getProcedimentoNome())
                .build();
    }
}
