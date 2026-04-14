package com.starter.procedimento_service.mappers;

import com.starter.procedimento_service.dto.AgendamentoRequestDto;
import com.starter.procedimento_service.dto.BuscarProcedimentoResponseDto;
import com.starter.procedimento_service.dto.ProcedimentoMessageDto;
import com.starter.procedimento_service.models.Agendamento;
import com.starter.procedimento_service.models.PreAgendamento;
import com.starter.procedimento_service.models.Procedimento;

public class AgendamentoMapper {
    public static Agendamento toEntity(ProcedimentoMessageDto request, PreAgendamento preAgendamento, Procedimento procedure){
        return Agendamento.builder()
                .id(preAgendamento.getAgendamentoId())
                .pacienteNome(request.pacienteNome())
                .pacienteEmail(request.pacienteEmail())
                .pacienteCpf(request.pacienteCpf())
                .pacienteIdade(request.idade())
                .pacienteSexo(request.sexo())
                .procedimento(procedure)
                .tipoProcedimento(procedure.getTipoProcedimento())
                .prioridade(preAgendamento.getPrioridade())
                .horarioInicio(request.horarioInicio())
                .horarioTermino(request.horarioInicio().plusMinutes(procedure.getDuracaoMin()))
                .build();
    }

    public static Agendamento toEntity(AgendamentoRequestDto request, PreAgendamento preAgendamento, Procedimento procedure){
        return Agendamento.builder()
                .id(preAgendamento.getAgendamentoId())
                .pacienteNome(request.pacienteNome())
                .pacienteCpf(request.pacienteCpf())
                .pacienteEmail(request.pacienteEmail())
                .pacienteIdade(request.idade())
                .pacienteSexo(request.sexo())
                .procedimento(procedure)
                .tipoProcedimento(procedure.getTipoProcedimento())
                .prioridade(preAgendamento.getPrioridade())
                .horarioInicio(request.horarioInicio())
                .horarioTermino(request.horarioInicio().plusMinutes(procedure.getDuracaoMin()))
                .build();
    }

    public static BuscarProcedimentoResponseDto responseDto(Agendamento agendamento) {
        return BuscarProcedimentoResponseDto.builder()
                .codigo(agendamento.getId().toString())
                .procedimento(agendamento.getProcedimento().getNome())
                .prioridade(agendamento.getPrioridade().toString())
                .horario(agendamento.getHorarioInicio().toString())
                .build();
    }
}
