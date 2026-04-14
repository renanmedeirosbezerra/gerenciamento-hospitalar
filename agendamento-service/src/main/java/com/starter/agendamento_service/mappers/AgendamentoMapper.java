package com.starter.agendamento_service.mappers;

import com.starter.agendamento_service.dto.AgendamentoConsultaRespDto;
import com.starter.agendamento_service.dto.AgendamentoProcResponseDto;
import com.starter.agendamento_service.dto.AgendamentoSuccessResponseDto;
import com.starter.agendamento_service.models.Paciente;

import java.time.format.DateTimeFormatter;

public class AgendamentoMapper {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    public static AgendamentoSuccessResponseDto formatarMensagemConsulta(AgendamentoConsultaRespDto consulta, Paciente patient){
        return AgendamentoSuccessResponseDto.builder()
                .mensagem(String.format("A consulta com %s de %s foi marcada para %s. " +
                                "Fique de olho em seu email e no spam com a confirmação do agendamento.",
                        consulta.especialidade(),
                        patient.getNome(),
                        consulta.horario().format(formatter))
                )
                .codigo("O código da sua consulta é: " + consulta.consultaId())
                .build();
    }

    public static AgendamentoSuccessResponseDto formatarMensagemProcedimento(AgendamentoProcResponseDto procedimento, Paciente patient){
        return AgendamentoSuccessResponseDto.builder()
                .mensagem(String.format("O procedimento %s de %s foi marcado para %s. " +
                                "Fique de olho em seu email e no spam com a confirmação do agendamento.",
                        procedimento.procedimento(),
                        patient.getNome(),
                        procedimento.horario().format(formatter))
                )
                .codigo("O código do seu procedimento é: " + procedimento.agendamentoId())
                .build();
    }
}
