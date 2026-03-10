package com.pwzt.fila.espera.infrastruct.config;

import com.pwzt.fila.espera.infrastruct.enumerator.Category;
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
        return QueueBuilder.durable(Category.SURGERY.getQueueName())
                .withArgument("x-max-priority", 10)
                .build();
    }

    @Bean
    public Queue emergencyQueue(){
        return QueueBuilder.durable(Category.EMERGENCY.getQueueName())
                .withArgument("x-max-priority", 10)
                .build();
    }

    @Bean
    public Queue consultationQueue(){
        return QueueBuilder.durable(Category.CONSULTATION.getQueueName())
                .withArgument("x-max-priority", 10)
                .build();
    }

    @Bean
    public Binding surgeryBinding(TopicExchange serviceExchange, Queue surgeryQueue){
        return BindingBuilder.bind(surgeryQueue)
                .to(serviceExchange)
                .with(Category.SURGERY.getRoutingKey());
    }

    @Bean
    public Binding emergencyBinding(TopicExchange serviceExchange, Queue emergencyQueue){
        return BindingBuilder.bind(emergencyQueue)
                .to(serviceExchange)
                .with(Category.EMERGENCY.getRoutingKey());
    }

    @Bean
    public Binding consultationBinding(TopicExchange serviceExchange, Queue consultationQueue){
        return BindingBuilder.bind(consultationQueue)
                .to(serviceExchange)
                .with(Category.CONSULTATION.getRoutingKey());
    }

}
