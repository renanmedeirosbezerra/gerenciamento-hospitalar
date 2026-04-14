package com.starter.procedimento_service.messaging;

import com.starter.procedimento_service.dto.ProcedimentoMessageDto;
import com.starter.procedimento_service.models.enums.Evento;
import com.starter.procedimento_service.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProcedimentoConsumer {
    private final AgendamentoService agendamentoService;

    @RabbitListener(queues = {"${rabbitmq.queue.procedure}"})
    public void consumerProcedimento(ProcedimentoMessageDto event){
        log.info("Recebido mensagem em Procedimento-service para processamento");
        if(event.evento() == Evento.CREATE){
            log.info("Evento: criar agendamento de procedimento");
            try{
                agendamentoService.agendarProcedimento(event);
            } catch (Exception ex) {
                throw new RuntimeException("Erro ao tentar criar agendamento");
            }

        }

        if(event.evento() == Evento.DELETE){
            log.info("Evento: deletar agendamento de procedimento");
            Long id = event.agendamentoId();
            agendamentoService.deletarAgendamento(id);
        }
    }
}
