package com.starter.clinica_service.messaging;

import com.starter.clinica_service.dto.ConsultaMessageDto;
import com.starter.clinica_service.models.enums.Evento;
import com.starter.clinica_service.services.ClinicaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ClinicaConsumer {
    private final ClinicaService clinicaService;

    @RabbitListener(queues = {"${rabbitmq.queue.clinic}"})
    public void consumerClinica(ConsultaMessageDto evento){
        log.info("Recebido mensagem em clínica-service para processamento");
        if(evento.evento() == Evento.CREATE){
            log.info("Evento: criar consulta");
            try {
                clinicaService.criarConsulta(evento);
            } catch (Exception ex) {
                throw new RuntimeException("Erro ao tentar criar agendamento");
            }
        }

        if(evento.evento() == Evento.DELETE){
            log.info("Evento: deletar consulta");
            Long id = evento.consultaId();
            clinicaService.deletarConsulta(id);
        }
    }
}
