package com.starter.clinica_service.mappers;

import com.starter.clinica_service.dto.*;
import com.starter.clinica_service.models.Consulta;
import com.starter.clinica_service.models.Medico;
import com.starter.clinica_service.models.PreConsulta;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ConsultaMapper {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    public static Consulta toEntity(ConsultaMessageDto request, PreConsulta preConsulta, int duracaoMin, Medico medico) {
        LocalDateTime start = request.horarioInicio();
        return Consulta.builder()
                .id(preConsulta.getConsultaId())
                .pacienteNome(request.pacienteNome())
                .pacienteEmail(request.pacienteEmail())
                .pacienteCpf(request.pacienteCpf())
                .pacienteIdade(request.idade())
                .pacienteSexo(request.sexo())
                .medico(medico)
                .horarioInicio(start)
                .horarioTermino(start.plusMinutes(duracaoMin))
                .build();
    }

    public static ConsultaResponseDto toDto(Consulta consulta){
        return ConsultaResponseDto.builder()
                .id(consulta.getId())
                .pacienteNome(consulta.getPacienteNome())
                .pacienteCpf(consulta.getPacienteCpf())
                .especialidade(consulta.getMedico().getEspecialidade())
                .horarioInicio(consulta.getHorarioInicio())
                .build();
    }

    public static BuscarConsultaResponseDto responseDto(Consulta consulta){
        return BuscarConsultaResponseDto.builder()
                .codigo(consulta.getId().toString())
                .medico(consulta.getMedico().getEspecialidade())
                .horario(String.valueOf(consulta.getHorarioInicio().format(formatter)))
                .build();
    }

    public static AtenderConsultaResponseDto atenderConsultaResponse(
            ClinicaResponseDto clinicaResponse,
            List<PreAgendamentoResponseDto> procedimentoResponse,
            Consulta consulta){
        if(procedimentoResponse.isEmpty()){
            return AtenderConsultaResponseDto.builder()
                    .mensagem("Não há procedimentos indicados pelos sintomas informados")
                    .doencasRelacionadas(clinicaResponse.doencasRelacionadas())
                    .build();
        }
        List<AtenderConsultaResponseDto.Procedimentos> procedimentos = procedimentoResponse.stream().map(
                procedimento -> new AtenderConsultaResponseDto.Procedimentos(
                        procedimento.procedimento(),
                        procedimento.agendamentoId().toString())
        ).toList();
        return AtenderConsultaResponseDto.builder()
                .mensagem(String.format("Procedimentos registrados sobre o CPF: %s, " +
                        "por favor agendar o horário em nosso sistema",
                        consulta.getPacienteCpf()))
                .doencasRelacionadas(clinicaResponse.doencasRelacionadas())
                .procedimentos(procedimentos)
                .build();
    }
}
