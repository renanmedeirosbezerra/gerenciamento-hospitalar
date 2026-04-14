package com.starter.clinica_service.messaging;

import com.starter.clinica_service.dto.ConsultaMessageDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ClinicaConsumerDLQ {

    @RabbitListener(queues = {"${rabbitmq.queue.dlq}"})
    public void consumeDLQ(ConsultaMessageDto evento){
        log.info("Recebido na DLQ falha no processamento de evento em procedimento-service. " +
                "Código do agendamento: " + evento.consultaId());
    }
}
