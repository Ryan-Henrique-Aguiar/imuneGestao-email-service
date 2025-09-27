package com.example.demo.adapters.producers;

import com.example.demo.dtos.Mail;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MailProducer {

    @Value("${broker.queue.email.name}")
    private String emailRoutingKey;

    private final RabbitTemplate rabbitTemplate;

    public MailProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishEmailMessage(String email, String patient, String date, String time) {
        var message = new Mail(email, patient, date, time);
        rabbitTemplate.convertAndSend("", emailRoutingKey, message);
    }

}