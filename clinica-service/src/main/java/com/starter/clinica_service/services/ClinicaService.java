package com.starter.clinica_service.services;

import com.starter.clinica_service.clients.ProcedimentoClient;
import com.starter.clinica_service.clients.SintomasDoencasClient;
import com.starter.clinica_service.dto.*;
import com.starter.clinica_service.exceptions.BusinessException;
import com.starter.clinica_service.exceptions.ForbiddenAccessException;
import com.starter.clinica_service.exceptions.ResourceNotFoundException;
import com.starter.clinica_service.mappers.ConsultaMapper;
import com.starter.clinica_service.mappers.PreConsultaMapper;
import com.starter.clinica_service.models.Consulta;
import com.starter.clinica_service.models.Medico;
import com.starter.clinica_service.models.PreConsulta;
import com.starter.clinica_service.models.enums.StatusConsulta;
import com.starter.clinica_service.repositories.ConsultaRepository;
import com.starter.clinica_service.repositories.MedicoRepository;
import com.starter.clinica_service.repositories.PreConsultaRepository;
import com.starter.clinica_service.utils.EmailSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClinicaService {
    private final ConsultaRepository consultaRepository;
    private final MedicoRepository medicoRepository;
    private final PreConsultaRepository preConsultaRepository;
    private final SintomasDoencasClient sintomasDoencasClient;
    private final ProcedimentoClient procedimentoClient;
    private final EmailSender emailSender;
    private final int duracaoMin = 30;

    public AgendamentoConsultaRespDto checarDisponibilidade(DisponibilidadeConsultaRequestDto request) {
        Medico medico = buscarMedicoPorEspecialidade(request.especialidade());
        if (!isAvailable(medico, request.horarioInicio())) {
            throw new BusinessException("CONFLITO_AGENDAMENTO",
                    String.format(
                            "A consulta com o %s já possui agendamento em %s",
                            medico.getEspecialidade(),
                            request.horarioInicio()
                    )
            );
        }
        PreConsulta preConsulta = preConsultaRepository.save(PreConsultaMapper.toEntity(request, medico));
        return PreConsultaMapper.toDto(preConsulta, medico);
    }

    public void criarConsulta(ConsultaMessageDto request) {
        PreConsulta preConsulta = buscarPreConsulta(request.consultaId());
        Medico medico = buscarMedicoPorId(preConsulta.getMedicoId());
        Consulta consulta = ConsultaMapper.toEntity(request, preConsulta, duracaoMin, medico);
        consulta.setStatus(StatusConsulta.CRIADA);
        Consulta consultaSalva = consultaRepository.save(consulta);
        emailSender.enviarEmailConsultaCriada(consultaSalva);
        preConsultaRepository.delete(preConsulta);
    }

    public AgendamentoConsultaRespDto atualizarConsulta(Long id, AtualizarConsultaRequestDto request) {
        Consulta consulta = buscarConsultaPorId(id);
        Medico medico = buscarMedicoPorEspecialidade(request.especialidade());
        if (!isAvailable(medico, request.novoHorario())) {
            throw new BusinessException("CONFLITO_AGENDAMENTO",
                    String.format(
                            "A consulta com o %s já possui agendamento em %s",
                            medico.getEspecialidade(),
                            request.novoHorario()
                    )
            );
        }
        consulta.setMedico(medico);
        consulta.setHorarioInicio(request.novoHorario());
        consulta.setHorarioTermino(request.novoHorario().plusMinutes(duracaoMin));
        consultaRepository.save(consulta);
        return PreConsultaMapper.toDto(consulta);
    }

    public List<BuscarConsultaResponseDto> buscarConsultas(List<Long> consultasId) {
        List<Consulta> consultasList = consultasId.stream().map(this::buscarConsultaPorId).toList();
        return consultasList.stream().map(ConsultaMapper::responseDto).toList();
    }

    public void deletarConsulta(Long id) {
        Consulta consulta = buscarConsultaPorId(id);
        consultaRepository.delete(consulta);
    }

    public AtenderConsultaResponseDto atenderConsulta(
            AtenderConsultaRequestDto request,
            String cpfHeader,
            String role,
            String token) {
        Consulta consulta = buscarConsultaPorId(request.codigo());
        boolean adminOuMed = role.toUpperCase().contains("ADMIN") || role.toUpperCase().contains("MEDICO");
        if(!adminOuMed && !consulta.getPacienteCpf().equals(cpfHeader)){
            throw new ForbiddenAccessException("Você não tem autorização para atender a esta consulta");
        }
        if (consulta.getStatus().equals(StatusConsulta.ATENDIDA)){
            throw new BusinessException("CONSULTA_ATENDIDA", "Esta consulta já foi atendida.");
        }
        ClinicaResponseDto sintomasClientResponse = buscarDoencasPorSintomas(request);
        List<PreAgendamentoResponseDto> procedimentoClientResponse = new ArrayList<>();
        if(!sintomasClientResponse.procedimentosIds().isEmpty()) {
            procedimentoClientResponse = criarReserva(sintomasClientResponse, consulta, token);
        }
        consulta.setStatus(StatusConsulta.ATENDIDA);
        consultaRepository.save(consulta);
        return ConsultaMapper.atenderConsultaResponse(sintomasClientResponse, procedimentoClientResponse, consulta);
    }

    public ClinicaResponseDto buscarDoencasPorSintomas(AtenderConsultaRequestDto request){
        return sintomasDoencasClient.buscarPorSintomas(
                ClinicaRequestDto.builder()
                        .sintomas(request.sintomas())
                        .build()
        );
    }

    public List<PreAgendamentoResponseDto> criarReserva(ClinicaResponseDto response, Consulta consulta, String token){
        return procedimentoClient.criarReserva(
                PreAgendamentoRequestDto.builder()
                        .pacienteCpf(consulta.getPacienteCpf())
                        .procedimentosIds(response.procedimentosIds())
                        .prioridade(response.prioridade())
                        .token(token)
                        .medicoEmail(consulta.getMedico().getEmail())
                        .build()
        );
    }

    public boolean isAvailable(Medico medico, LocalDateTime inicio) {
        LocalDateTime fim = inicio.plusMinutes(duracaoMin);
        List<Consulta> conflitos = consultaRepository.findConflicts(medico, inicio, fim);
        return conflitos.isEmpty();
    }

    private Consulta buscarConsultaPorId(Long id) {
        return consultaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Consulta não encontrada."));
    }

    private PreConsulta buscarPreConsulta(Long id) {
        return preConsultaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Erro ao buscar confirmação de disponibilidade."));
    }

    private Medico buscarMedicoPorEspecialidade(String specialty){
        return medicoRepository.findByEspecialidade(specialty).orElseThrow(
                () -> new ResourceNotFoundException("Médico não encontrado pela especialidade informada")
        );
    }

    private Medico buscarMedicoPorId(Long doctorId){
        return medicoRepository.findById(doctorId).orElseThrow(
                () -> new ResourceNotFoundException("Médico não encontrado pelo ID informado")
        );
    }
}