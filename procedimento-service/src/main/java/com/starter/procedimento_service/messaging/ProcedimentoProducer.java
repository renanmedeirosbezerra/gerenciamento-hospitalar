package com.starter.procedimento_service.messaging;

import com.starter.procedimento_service.dto.ProcedimentoClinicMessageDto;
import com.starter.procedimento_service.exceptions.ClientIntegrationException;
import com.starter.procedimento_service.models.Procedimento;
import com.starter.procedimento_service.models.enums.Evento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProcedimentoProducer {
    @Value("${rabbitmq.exchange.symptom_disease}")
    private String exchangeProcedimento;

    @Value("${rabbitmq.routing.symptom_disease.create}")
    private String criarProcedimentoKey;

    @Value("${rabbitmq.routing.symptom_disease.update}")
    private String atualizarProcedimentoKey;

    @Value("${rabbitmq.routing.symptom_disease.delete}")
    private String deletarProcedimentoKey;

    private final RabbitTemplate rabbitTemplate;

    public void enviarCriarProcedimento(Procedimento procedimento){
        ProcedimentoClinicMessageDto message = ProcedimentoClinicMessageDto.builder()
                .id(procedimento.getId())
                .nome(procedimento.getNome())
                .evento(Evento.CREATE)
                .build();
        try{
            rabbitTemplate.convertAndSend(exchangeProcedimento, criarProcedimentoKey, message);
            log.info("Enviado mensagem para cadastro de procedimento em sintomas-doencas-service");
        } catch (Exception ex) {
            throw new ClientIntegrationException("Falha ao enviar mensagem pelo message broker");
        }
    }

    public void enviarAtualizarProcedimento(Procedimento procedimento){
        ProcedimentoClinicMessageDto message = ProcedimentoClinicMessageDto.builder()
                .id(procedimento.getId())
                .nome(procedimento.getNome())
                .evento(Evento.UPDATE)
                .build();
        try{
            rabbitTemplate.convertAndSend(exchangeProcedimento, atualizarProcedimentoKey, message);
            log.info("Enviado mensagem para atualizar procedimento em sintomas-doencas-service");
        } catch (Exception ex) {
            throw new ClientIntegrationException("Falha ao enviar mensagem pelo message broker");
        }
    }

    public void enviarDeletarProcedimento(Procedimento procedimento){
        ProcedimentoClinicMessageDto message = ProcedimentoClinicMessageDto.builder()
                .id(procedimento.getId())
                .nome(procedimento.getNome())
                .evento(Evento.DELETE)
                .build();
        try{
            rabbitTemplate.convertAndSend(exchangeProcedimento, deletarProcedimentoKey, message);
            log.info("Enviado mensagem para deletar procedimento em sintomas-doencas-service");
        } catch (Exception ex) {
            throw new ClientIntegrationException("Falha ao enviar mensagem pelo message broker");
        }
    }
}
