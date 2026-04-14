package com.starter.clinica_service.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Value("${rabbitmq.exchange.domain}")
    private String exchange;

    @Value("${rabbitmq.exchange.dlx}")
    private String dlxExchange;

    @Value("${rabbitmq.queue.clinic}")
    private String queue;

    @Value("${rabbitmq.queue.dlq}")
    private String dlqQueue;

    @Value("${rabbitmq.routing.consulta.create}")
    private String criarConsultaKey;

    @Value("${rabbitmq.routing.consulta.delete}")
    private String deletarConsultaKey;

    @Value("${rabbitmq.routing.consulta.dlq}")
    private String dlqConsultaKey;

    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(exchange);
    }

    @Bean
    public TopicExchange dlxExchange() {
        return new TopicExchange(dlxExchange);
    }

    @Bean
    public Queue queue(){
        return QueueBuilder.durable(queue)
                .deadLetterExchange(dlxExchange)
                .deadLetterRoutingKey(dlqConsultaKey)
                .build();
    }

    @Bean
    public Queue dlqQueue(){
        return new Queue(dlqQueue);
    }

    @Bean
    public Binding dlqBinding(){
        return BindingBuilder
                .bind(dlqQueue())
                .to(dlxExchange())
                .with(dlqConsultaKey);
    }

    @Bean
    public Binding bindingCriarConsulta(){
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(criarConsultaKey);
    }

    @Bean
    public Binding bindingDeletarConsulta(){
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(deletarConsultaKey);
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
