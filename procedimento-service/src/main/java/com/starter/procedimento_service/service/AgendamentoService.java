package com.starter.procedimento_service.service;

import com.starter.procedimento_service.messaging.ProcedimentoProducer;
import com.starter.procedimento_service.repositories.AgendamentoRepository;
import com.starter.procedimento_service.repositories.PreAgendamentoRepository;
import com.starter.procedimento_service.repositories.ProcedimentoRepository;
import com.starter.procedimento_service.dto.*;
import com.starter.procedimento_service.exceptions.BusinessException;
import com.starter.procedimento_service.exceptions.ResourceNotFoundException;
import com.starter.procedimento_service.mappers.AgendamentoMapper;
import com.starter.procedimento_service.mappers.PreAgendamentoMapper;
import com.starter.procedimento_service.models.Agendamento;
import com.starter.procedimento_service.models.PreAgendamento;
import com.starter.procedimento_service.models.Procedimento;
import com.starter.procedimento_service.models.enums.Prioridade;
import com.starter.procedimento_service.models.enums.TipoProcedimento;
import com.starter.procedimento_service.utils.EmailSender;
import com.starter.procedimento_service.utils.TokenIntrospectionResponse;
import com.starter.procedimento_service.utils.TokenValidationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AgendamentoService {
    private final ProcedimentoRepository procedimentoRepository;
    private final PreAgendamentoRepository preAgendamentoRepository;
    private final AgendamentoRepository agendamentoRepository;
    private final TokenValidationService tokenValidationService;
    private final EmailSender emailSender;
    private final ProcedimentoProducer producer;

    public AgendamentoProcResponseDto checarDisponibilidade(DisponibilidadeProcRequestDto request) {
        Procedimento procedimento = buscarProcedimentoPorNome(request.procedimento());
        validarAltaComplexidade(procedimento);
        if (!isAvailable(procedimento, request.prioridade(), request.horarioInicio())) {
            throw new BusinessException("CONFLITO_AGENDAMENTO",
                    String.format("O procedimento %s já possui agendamento em %s",
                            procedimento.getNome(),
                            request.horarioInicio()));
        }
        PreAgendamento preAgendamento = preAgendamentoRepository.save(PreAgendamentoMapper.toEntity(request, procedimento));
        return PreAgendamentoMapper.toDto(preAgendamento, procedimento);
    }

    public List<PreAgendamentoResponseDto> criarReserva(PreAgendamentoRequestDto request) {
        TokenIntrospectionResponse response = tokenValidationService.validate(request.token());
        if(!response.getUsername().equalsIgnoreCase(request.medicoEmail())){
            throw new BusinessException("INVALID_CREDENTIAL", "Credenciais médicas inválidas para a solicitação dos exames");
        }

        List<Procedimento> procedimentoList = request.procedimentosIds()
                .stream()
                .map(this::busProcedimentoPorId)
                .toList();
        List<PreAgendamento> agendamentoList = procedimentoList.stream().map(
                procedimento -> preAgendamentoRepository.save(
                        PreAgendamentoMapper.toEntity(request, procedimento))
        ).toList();
        return agendamentoList.stream().map(PreAgendamentoMapper::toDto).toList();
    }

    public AgendamentoProcResponseDto marcarHorario(AgendamentoRequestDto request) {
        PreAgendamento preAgendamento = buscarPreAgendamento(request.agendamentoId());
        Procedimento procedimento = busProcedimentoPorId(preAgendamento.getProcedimentoId());
        if (!isAvailable(procedimento, preAgendamento.getPrioridade(), request.horarioInicio())) {
            throw new BusinessException("CONFLITO_AGENDAMENTO",
                    String.format("O procedimento %s já possui agendamento em %s",
                            procedimento.getNome(), request.horarioInicio()));
        }
        Agendamento agendamento = AgendamentoMapper.toEntity(request, preAgendamento, procedimento);
        Agendamento agendamentoSalvo = agendamentoRepository.save(agendamento);
        emailSender.enviarEmailProcedimentoCriado(agendamentoSalvo);
        preAgendamentoRepository.delete(preAgendamento);
        return PreAgendamentoMapper.toDto(agendamentoSalvo);
    }

    public AgendamentoProcResponseDto atualizarAgendamento(Long id, AtualizarProcedimentoRequestDto request) {
        Agendamento agendamento = buscarAgendamentoPorId(id);
        if (!isAvailable(agendamento.getProcedimento(), agendamento.getPrioridade(), request.novoHorario())) {
            throw new BusinessException("CONFLITO_AGENDAMENTO",
                    String.format("O procedure %s já possui agendamento em %s",
                            agendamento.getProcedimento().getNome(), request.novoHorario()));
        }
        agendamento.setHorarioInicio(request.novoHorario());
        agendamento.setHorarioTermino(request
                .novoHorario()
                .plusMinutes(agendamento.getProcedimento().getDuracaoMin()));
        agendamentoRepository.save(agendamento);
        return PreAgendamentoMapper.toDto(agendamento);
    }

    public List<BuscarProcedimentoResponseDto> buscarAgendamentos(List<Long> procedimentoId) {
        List<Agendamento> agendamentosList = procedimentoId.stream().map(this::buscarAgendamentoPorId).toList();
        return agendamentosList.stream().map(AgendamentoMapper::responseDto).toList();
    }

    public void deletarAgendamento(Long id) {
        Agendamento agendamento = buscarAgendamentoPorId(id);
        agendamentoRepository.delete(agendamento);
    }


    public boolean isAvailable(Procedimento procedimento, Prioridade prioridade, LocalDateTime inicio) {
        List<Agendamento> conflitos = listarConflitos(procedimento, inicio);
        if (prioridade != Prioridade.EMERGENCIAL) {
            return conflitos.isEmpty();
        }
        if (!conflitos.isEmpty()) {
            conflitos.forEach(conflito -> {
                if (conflito.getPrioridade().equals(Prioridade.EMERGENCIAL)) {
                    throw new BusinessException("CONFLITO_AGENDAMENTO", "Um procedimento Emergencial já está agendado no horário solicitado");
                }
            });
            enviarEmailCancelamento(conflitos);
            agendamentoRepository.deleteAll(conflitos);
        }
        return true;
    }

    public List<Agendamento> listarConflitos(Procedimento procedimento, LocalDateTime inicio) {
        LocalDateTime fim = inicio.plusMinutes(procedimento.getDuracaoMin());
        return procedimento.getTipoProcedimento() == TipoProcedimento.LE
                ? agendamentoRepository.findConflitosLE(inicio, fim, procedimento.getId())
                : agendamentoRepository.findConflitosCC(inicio, fim);
    }

    public Agendamento buscarAgendamentoPorId(Long id) {
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agendamento não encontrado."));
    }

    private Procedimento buscarProcedimentoPorNome(String nome) {
        return procedimentoRepository.findByNome(nome)
                .orElseThrow(() -> new ResourceNotFoundException("Procedimento não encontrado."));
    }

    private Procedimento busProcedimentoPorId(Long id) {
        return procedimentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Procedimento não encontrado."));
    }

    private PreAgendamento buscarPreAgendamento(Long id) {
        return preAgendamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pré-agendamento não encontrado."));
    }

    private void validarAltaComplexidade(Procedimento procedimento) {
        if (procedimento.isHighComplexity()) {
            throw new BusinessException("ALTA_COMPLEXIDADE", "Alta complexidade exige guia médica.");
        }
    }

    public void agendarProcedimento(ProcedimentoMessageDto request) {
        PreAgendamento preAgendamento = buscarPreAgendamento(request.agendamentoId());
        Procedimento procedimento = busProcedimentoPorId(preAgendamento.getProcedimentoId());
        Agendamento agendamento = AgendamentoMapper.toEntity(request, preAgendamento, procedimento);
        Agendamento agendamentoSalvo = agendamentoRepository.save(agendamento);
        emailSender.enviarEmailProcedimentoCriado(agendamentoSalvo);
        preAgendamentoRepository.delete(preAgendamento);
    }

    private void enviarEmailCancelamento(List<Agendamento> conflitos) {
        conflitos.forEach(emailSender::enviarEmailProcedimentoCancelado);
    }
}