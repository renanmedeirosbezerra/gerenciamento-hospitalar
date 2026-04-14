package com.starter.agendamento_service.messaging;

import com.starter.agendamento_service.dto.*;
import com.starter.agendamento_service.exceptions.ClientIntegrationException;
import com.starter.agendamento_service.models.Paciente;
import com.starter.agendamento_service.models.enums.Evento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AgendamentoProducer {
    @Value("${rabbitmq.exchange.domain}")
    private String exchange;

    @Value("${rabbitmq.routing.consulta.create}")
    private String criarConsultaKey;

    @Value("${rabbitmq.routing.consulta.delete}")
    private String deletarConsultaKey;

    @Value("${rabbitmq.routing.procedimento.create}")
    private String criarProcedimentoKey;

    @Value("${rabbitmq.routing.procedimento.delete}")
    private String deletarProcedimentoKey;

    private final RabbitTemplate rabbitTemplate;

    public void enviarCriarConsulta(AgendamentoConsultaRespDto consulta, Paciente paciente) {
        ConsultaMessageDto mensagem = ConsultaMessageDto.builder()
                .evento(Evento.CREATE)
                .consultaId(consulta.consultaId())
                .pacienteNome(paciente.getNome())
                .pacienteCpf(paciente.getCpf())
                .pacienteEmail(paciente.getEmail())
                .idade(paciente.getIdade())
                .sexo(paciente.getSexo())
                .horarioInicio(consulta.horario())
                .build();
        try {
            rabbitTemplate.convertAndSend(exchange, criarConsultaKey, mensagem);
            log.info("Enviado mensagem para criação em clínica-service");
        } catch (Exception ex) {
            throw new ClientIntegrationException("Falha ao enviar mensagem pelo message broker");
        }
    }

    public void enviarCriarProcedimento(AgendamentoProcResponseDto agendamento, Paciente paciente) {
        ProcedimentoMessageDto mensagem = ProcedimentoMessageDto.builder()
                .evento((Evento.CREATE))
                .agendamentoId(agendamento.agendamentoId())
                .pacienteNome(paciente.getNome())
                .pacienteEmail(paciente.getEmail())
                .pacienteCpf(paciente.getCpf())
                .idade(paciente.getIdade())
                .sexo(paciente.getSexo())
                .horarioInicio(agendamento.horario())
                .build();
        try{
            rabbitTemplate.convertAndSend(exchange, criarProcedimentoKey, mensagem);
            log.info("Enviado mensagem para criação em procedimento-service");
        } catch (Exception ex) {
            throw new ClientIntegrationException("Falha ao enviar mensagem pelo message broker");
        }
    }

    public void enviarDeletarConsulta(Long id) {
        ConsultaMessageDto mensagem = ConsultaMessageDto.builder()
                .evento(Evento.DELETE)
                .consultaId(id)
                .build();
        rabbitTemplate.convertAndSend(exchange, deletarConsultaKey, mensagem);
        log.info("Enviado mensagem para deleção em clínica-service");
    }

    public void enviarDeletarProcedimento(Long id) {
        ProcedimentoMessageDto mensagem = ProcedimentoMessageDto.builder()
                .evento(Evento.DELETE)
                .agendamentoId(id)
                .build();
        try{
            rabbitTemplate.convertAndSend(exchange, deletarProcedimentoKey, mensagem);
            log.info("Enviado mensagem para deleção em procedimento-service");
        } catch (Exception ex) {
            throw new ClientIntegrationException("Falha ao enviar mensagem pelo message broker");
        }

    }
}
