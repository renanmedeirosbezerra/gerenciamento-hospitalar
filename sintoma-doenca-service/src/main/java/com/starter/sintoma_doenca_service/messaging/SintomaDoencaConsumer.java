package com.starter.sintoma_doenca_service.messaging;

import com.starter.sintoma_doenca_service.dto.ProcedimentoClinicMessageDto;
import com.starter.sintoma_doenca_service.services.ProcedimentoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SintomaDoencaConsumer {
    private final ProcedimentoService procedimentoService;

    @RabbitListener(queues = {"${rabbitmq.queue.symptom_disease}"})
    public void consumerProcedimento(ProcedimentoClinicMessageDto event){
        log.info("Recebido mensagem em Procedimento-service para processamento");
        switch (event.evento()){
            case CREATE -> procedimentoService.criarProcedimento(event.id(), event.nome());
            case UPDATE -> procedimentoService.atualizarProcedimento(event.id(), event.nome());
            case DELETE -> procedimentoService.deletarProcedimento(event.id());
            default -> log.info("Erro ao processar mensagem recebida.");
        }
    }
}
