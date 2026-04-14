package com.starter.procedimento_service.utils;


import com.starter.procedimento_service.models.Agendamento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailSender {
    @Value("${email.api.address}")
    private String emailApi;

    private final JavaMailSender emailSender;

    public void enviarEmailProcedimentoCriado(Agendamento agendamento) {
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(agendamento.getPacienteEmail());
            message.setFrom(emailApi);
            message.setSubject("Agendamento procedimento confirmado");
            message.setText(String.format("""
                Olá %s,
    
                Seu procedimento foi agendada com sucesso!
    
                Procedimento: %s
                Data: %s
    
                Obrigado!
                """,
                    agendamento.getPacienteNome(),
                    agendamento.getProcedimento().getNome(),
                    agendamento.getHorarioInicio()
            ));
            emailSender.send(message);
            log.info("Enviado email de confirmação de agendamento de procedimento");
        } catch (Exception ex) {
            log.warn("Falha ao enviar email de confirmação de agendamento de procedimento");
        }
    }

    public void enviarEmailProcedimentoCancelado(Agendamento agendamento) {
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(agendamento.getPacienteEmail());
            message.setFrom(emailApi);
            message.setSubject("Agendamento procedimento cancelado");
            message.setText(String.format("""
                Olá %s,
    
                Sentimos muito em informar que seu procedimento %s que estava agendado para %s foi cancelado devido a uma emergência.
                Solicitamos que agende uma nova data em nosso sistema.
                
                Código do agendamento: %s
                
                Pedimos desculpas pela inconveniência, e prezamos por sua compreensão.
    
                Obrigado!
                """,
                    agendamento.getPacienteNome(),
                    agendamento.getProcedimento().getNome(),
                    agendamento.getHorarioInicio(),
                    agendamento.getId()
            ));
            emailSender.send(message);
            log.info("Enviado email de cancelamento de agendamento de procedimento");
        } catch (Exception ex) {
            log.warn("Falha ao enviar email de cancelamento de agendamento de procedimento");
        }
    }
}
