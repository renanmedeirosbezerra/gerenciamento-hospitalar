package com.starter.procedimento_service.config;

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

    @Value("${rabbitmq.queue.procedure}")
    private String queue;

    @Value("${rabbitmq.queue.dlq}")
    private String dlqQueue;

    @Value("${rabbitmq.routing.procedure.create}")
    private String criarProcedimentoKey;

    @Value("${rabbitmq.routing.procedure.delete}")
    private String deletarProcedimentoKey;

    @Value("${rabbitmq.routing.procedure.dlq}")
    private String dlqProcedimentoKey;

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
                .deadLetterRoutingKey(dlqProcedimentoKey)
                .build();
    }

    @Bean Queue dlqQueue(){
        return new Queue(dlqQueue);
    }

    @Bean
    public Binding bindingCriarProcedimento(){
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(criarProcedimentoKey);
    }

    @Bean
    public Binding bindingDeletarProcedimento(){
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(deletarProcedimentoKey);
    }

    @Bean
    public Binding dlqBinding(){
        return BindingBuilder
                .bind(dlqQueue())
                .to(dlxExchange())
                .with(dlqProcedimentoKey);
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
