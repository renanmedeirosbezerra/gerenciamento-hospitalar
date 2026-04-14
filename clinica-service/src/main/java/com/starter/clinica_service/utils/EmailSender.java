package com.starter.clinica_service.utils;


import com.starter.clinica_service.dto.AgendamentoConsultaRespDto;
import com.starter.clinica_service.models.Consulta;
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

    public void enviarEmailConsultaCriada(Consulta consulta) {
        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(consulta.getPacienteEmail());
            message.setFrom(emailApi);
            message.setSubject("Consulta confirmada");
            message.setText(String.format("""
                Olá %s,
    
                Sua consulta foi agendada com sucesso!
    
                Médico: %s
                Data: %s
    
                Obrigado!
                """,
                    consulta.getPacienteNome(),
                    consulta.getMedico().getEspecialidade(),
                    consulta.getHorarioInicio()
            ));
            emailSender.send(message);
            log.info("Enviado email de confirmação de agendamento de consulta");
        }catch (Exception ex){
            log.warn("Falha ao enviar email de confirmação de agendamento de consulta");
        }
    }
}
