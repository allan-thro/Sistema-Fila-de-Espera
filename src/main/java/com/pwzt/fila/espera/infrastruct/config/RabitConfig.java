package com.pwzt.fila.espera.infrastruct.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class RabitConfig {

    @Bean
    public TopicExchange serviceExchange(){
        return new TopicExchange("service.exchange");
    }

    @Bean
    public Queue surgeryQueue(){
        return QueueBuilder.durable("queue.surgery")
                .withArgument("x-max-priority", 10)
                .build();
    }

    @Bean
    public Queue emergencyQueue(){
        return QueueBuilder.durable("queue.emergency")
                .withArgument("x-max-priority", 10)
                .build();
    }

    @Bean
    public Queue consultationQueue(){
        return QueueBuilder.durable("queue.consultation")
                .withArgument("x-max-priority", 10)
                .build();
    }

    @Bean
    public Binding surgeryBinding(TopicExchange serviceExchange, Queue surgeryQueue){
        return BindingBuilder.bind(surgeryQueue)
                .to(serviceExchange)
                .with("service.surgery");
    }

    @Bean
    public Binding emergencyBinding(TopicExchange serviceExchange, Queue emergencyQueue){
        return BindingBuilder.bind(emergencyQueue)
                .to(serviceExchange)
                .with("service.emergency");
    }

    @Bean
    public Binding consultationBinding(TopicExchange serviceExchange, Queue consultationQueue){
        return BindingBuilder.bind(consultationQueue)
                .to(serviceExchange)
                .with("service.consultation");
    }

}
