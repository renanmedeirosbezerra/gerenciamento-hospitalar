package com.starter.agendamento_service.services;

import com.starter.agendamento_service.clients.ClinicaClient;
import com.starter.agendamento_service.clients.ProcedimentoClient;
import com.starter.agendamento_service.dto.*;
import com.starter.agendamento_service.exceptions.BusinessException;
import com.starter.agendamento_service.exceptions.ClientIntegrationException;
import com.starter.agendamento_service.exceptions.ForbiddenAccessException;
import com.starter.agendamento_service.exceptions.ResourceNotFoundException;
import com.starter.agendamento_service.mappers.AgendamentoMapper;
import com.starter.agendamento_service.messaging.AgendamentoProducer;
import com.starter.agendamento_service.models.Consulta;
import com.starter.agendamento_service.models.Paciente;
import com.starter.agendamento_service.models.Procedimento;
import com.starter.agendamento_service.models.enums.Prioridade;
import com.starter.agendamento_service.repositories.ConsultaRepository;
import com.starter.agendamento_service.repositories.PacienteRepository;
import com.starter.agendamento_service.repositories.ProcedimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {
    private final PacienteRepository pacienteRepository;
    private final ClinicaClient clinicaClient;
    private final ProcedimentoClient procedimentoClient;
    private final ConsultaRepository consultaRepository;
    private final ProcedimentoRepository procedimentoRepository;
    private final AgendamentoProducer producer;

    public AgendamentoSuccessResponseDto criarConsulta(CadastroConsultaRequestDto request, String cpfHeader, String role) {
        Paciente paciente = buscarPacientePorCpf(request.paciente().cpf());
        if(!checarValidadeData(request.horario())){
            throw new BusinessException("DATA_INVALIDA", "A data desejada não pode ser anterior a data atual");
        }
        if(!checarValidadeUsuario(cpfHeader, request.paciente().cpf(), role)) {
            throw new ForbiddenAccessException("Você não tem autorização para criar este agendamento");
        }
        try{
            AgendamentoConsultaRespDto consulta = clinicaClient.checarDisponibilidade(
                    DisponibilidadeConsultaRequestDto.builder()
                            .especialidade(request.medico())
                            .pacienteCpf(paciente.getCpf())
                            .horarioInicio(request.horario())
                            .build()
            );
            Consulta consultaEntity = Consulta.builder()
                    .consultaId(consulta.consultaId())
                    .paciente(paciente)
                    .build();
            consultaRepository.save(consultaEntity);
            producer.enviarCriarConsulta(consulta, paciente);
            return AgendamentoMapper.formatarMensagemConsulta(consulta, paciente);
        } catch (Exception ex){
            throw new ClientIntegrationException(ex.getMessage());
        }
    }

    public AgendamentoSuccessResponseDto criarProcedimento(CadastroProcedimentoRequestDto request, String cpfHeader, String role) {
        Paciente paciente = buscarPacientePorCpf(request.paciente().cpf());
        if(!checarValidadeData(request.horario())){
            throw new BusinessException("DATA_INVALIDA", "A data desejada não pode ser anterior a data atual");
        }
        if(!checarValidadeUsuario(cpfHeader, request.paciente().cpf(), role)) {
            throw new ForbiddenAccessException("Você não tem autorização para criar este agendamento");
        }
        try{
            AgendamentoProcResponseDto agendamento = procedimentoClient.checarDisponibilidade(
                    DisponibilidadeProcRequestDto.builder()
                            .procedimento(request.procedimento())
                            .pacienteCpf(paciente.getCpf())
                            .prioridade(Prioridade.NORMAL)
                            .horarioInicio(request.horario())
                            .build()
            );
            Procedimento procedimentoEntity = Procedimento.builder()
                            .procedimentoId(agendamento.agendamentoId())
                            .paciente(paciente)
                            .build();
            procedimentoRepository.save(procedimentoEntity);
            producer.enviarCriarProcedimento(agendamento, paciente);
            return AgendamentoMapper.formatarMensagemProcedimento(agendamento, paciente);
        } catch (Exception ex){
            throw new ClientIntegrationException(ex.getMessage());
        }
    }

    public AgendamentoSuccessResponseDto atualizarConsulta(AtualizarConsultaRequestDto request, Long consultaId, String cpfHeader, String role) {
        Consulta consulta = consultaRepository.findById(consultaId).orElseThrow(
                () -> new ResourceNotFoundException("Não encontrado consulta pelo ID informado"));
        boolean autorizado = role.toUpperCase().contains("ADMIN") || consulta.getPaciente().getCpf().equals(cpfHeader);
        if (!autorizado) {
            throw new ForbiddenAccessException("Você não tem autorização para alterar este agendamento");
        }
        if (!checarValidadeData(request.novoHorario())) {
            throw new BusinessException("DATA_INVALIDA", "A data desejada não pode ser anterior a data atual");
        }
        try{
            AgendamentoConsultaRespDto response = clinicaClient.atualizarConsulta(consultaId, request);
            return AgendamentoMapper.formatarMensagemConsulta(response, consulta.getPaciente());
        } catch (Exception ex) {
            throw new ClientIntegrationException(ex.getMessage());
        }
    }

    public AgendamentoSuccessResponseDto atualizarProcedimento(AtualizarProcedimentoRequestDto request, Long procedimentoId, String cpfHeader, String role) {
        Procedimento procedimento = procedimentoRepository.findById(procedimentoId).orElseThrow(
                () -> new ResourceNotFoundException("Agendamento do procedimento não encontrado pelo ID informado")
        );
        boolean autorizado = role.toUpperCase().contains("ADMIN") || procedimento.getPaciente().getCpf().equals(cpfHeader);
        if (!autorizado) {
            throw new ForbiddenAccessException("Você não tem autorização para alterar este agendamento");
        }
        if(!checarValidadeData(request.novoHorario())){
            throw new BusinessException("DATA_INVALIDA", "A data desejada não pode ser anterior a data atual");
        }
        try{
            AgendamentoProcResponseDto response = procedimentoClient.atualizarAgendamento(procedimentoId, request);
            return AgendamentoMapper.formatarMensagemProcedimento(response, procedimento.getPaciente());
        } catch (Exception ex) {
            throw new ClientIntegrationException(ex.getMessage());
        }
    }

    public List<BuscarConsultaResponseDto> buscarConsultasPeloCpf(String cpf) {
        Paciente paciente = buscarPacientePorCpf(cpf);
        List<Long> consultaIds =
                consultaRepository.findIdsByPacienteId(paciente.getId());
        if (consultaIds.isEmpty()) {
            return List.of();
        }
        try {
            return clinicaClient.buscarConsultas(consultaIds);
        } catch (Exception ex) {
            throw new ClientIntegrationException("Erro ao buscar consultas no serviço de clínica");
        }
    }

    public List<BuscarProcedimentoResponseDto> buscarProcedimentosPorCpf(String cpf) {
        Paciente paciente = buscarPacientePorCpf(cpf);
        List<Long> procedimentoIds =
                procedimentoRepository.findIdsByPacienteId(paciente.getId());
        if (procedimentoIds.isEmpty()) {
            return List.of();
        }
        try {
            return procedimentoClient.buscarAgendamentos(procedimentoIds);
        } catch (Exception ex) {
            throw new ClientIntegrationException("Erro ao buscar procedimentos no serviço externo");
        }
    }

    public void deletarConsulta(Long consultaId, String cpfHeader, String role) {
        Consulta consulta = consultaRepository.findById(consultaId).orElseThrow(
                () -> new ResourceNotFoundException("Não encontrado consulta pelo ID informado"));
        boolean autorizado = role.toUpperCase().contains("ADMIN") || consulta.getPaciente().getCpf().equals(cpfHeader);
        if (!autorizado) {
            throw new ForbiddenAccessException("Você não tem autorização para alterar este agendamento");
        }
        try {
            consultaRepository.deleteById(consultaId);
            producer.enviarDeletarConsulta(consultaId);
        } catch (Exception ex) {
            throw new ClientIntegrationException("Erro ao deletar consulta");
        }
    }

    public void deletarProcedimento(Long procedimentoId, String cpfHeader, String role) {
        Procedimento procedimento = procedimentoRepository.findById(procedimentoId).orElseThrow(
                () -> new ResourceNotFoundException("Agendamento do procedimento não encontrado pelo ID informado")
        );
        boolean autorizado = role.toUpperCase().contains("ADMIN") || procedimento.getPaciente().getCpf().equals(cpfHeader);
        if (!autorizado) {
            throw new ForbiddenAccessException("Você não tem autorização para alterar este agendamento");
        }
        try {
            procedimentoRepository.deleteById(procedimentoId);
            producer.enviarDeletarProcedimento(procedimentoId);
        } catch (Exception ex) {
            throw new ClientIntegrationException("Erro ao deletar procedimento");
        }
    }

    public AgendamentoSuccessResponseDto marcarProcedimento(MarcarHorarioRequestDto request, String cpfHeader) {
        Paciente paciente = buscarPacientePorCpf(cpfHeader);
        if(!checarValidadeData(request.horario())){
            throw new BusinessException("DATA_INVALIDA", "A data desejada não pode ser anterior a data atual");
        }
        try{
            AgendamentoProcResponseDto agendamento = procedimentoClient.marcarHorario(
                    AgendamentoRequestDto.builder()
                            .agendamentoId(request.codigo())
                            .pacienteNome(paciente.getNome())
                            .pacienteEmail(paciente.getEmail())
                            .pacienteCpf(paciente.getCpf())
                            .idade(paciente.getIdade())
                            .sexo(paciente.getSexo())
                            .horarioInicio(request.horario())
                            .build()
            );
            Procedimento procedimentoEntity = Procedimento.builder()
                    .procedimentoId(agendamento.agendamentoId())
                    .paciente(paciente)
                    .build();
            procedimentoRepository.save(procedimentoEntity);
            return AgendamentoMapper.formatarMensagemProcedimento(agendamento, paciente);
        } catch (Exception ex) {
            throw new ClientIntegrationException("Erro ao agendar procedimento");
        }
    }

    private Paciente buscarPacientePorCpf(String cpf) {
        return pacienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não encontrado pelo cpf informado."));
    }

    public boolean checarValidadeData(LocalDateTime dataRequest){
        LocalDateTime dataAgora = LocalDateTime.now();
        System.out.println(dataAgora);
        System.out.println(dataRequest);
        return !dataRequest.isBefore(dataAgora);
    }

    public boolean checarValidadeUsuario(String cpfHeader, String cpfRequest, String role){
        if(role.toUpperCase().contains("ADMIN")){
            return true;
        }else{
            return cpfHeader.equals(cpfRequest);
        }
    }
}
