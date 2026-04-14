package com.starter.procedimento_service.messaging;

import com.starter.procedimento_service.dto.ProcedimentoMessageDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProcedimentoConsumerDLQ {

    @RabbitListener(queues = {"${rabbitmq.queue.dlq}"})
    public void consumeDLQ(ProcedimentoMessageDto evento){
        log.info("Recebido na DLQ falha no processamento de evento em procedimento-service. " +
                "Código do agendamento: " + evento.agendamentoId());
    }
}
