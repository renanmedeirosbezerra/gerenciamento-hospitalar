package com.starter.sintoma_doenca_service.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Value("${rabbitmq.exchange.sympton_disease}")
    private String exchange;

    @Value("${rabbitmq.queue.symptom_disease}")
    private String queue;

    @Value("${rabbitmq.routing.clinic_procedure.create}")
    private String criarProcedimentoKey;

    @Value("${rabbitmq.routing.clinic_procedure.update}")
    private String atualizarProcedimentoKey;

    @Value("${rabbitmq.routing.clinic_procedure.delete}")
    private String deletarProcedimentoKey;

    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(exchange);
    }

    @Bean
    public Queue queue(){
        return new Queue(queue);
    }

    @Bean
    public Binding bindingCriarProcedimento(){
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(criarProcedimentoKey);
    }

    @Bean
    public Binding bindingAtualizarProcedimento(){
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(atualizarProcedimentoKey);
    }

    @Bean
    public Binding bindingDeletarProcedimento(){
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(deletarProcedimentoKey);
    }

    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(
            ConnectionFactory connectionFactory,
            MessageConverter converter) {

        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        return template;
    }
}
