package com.micro.sender.service;

import com.micro.sender.config.RabbitMQConfig;
import com.micro.sender.dto.Notification;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    private final RabbitTemplate rabbitTemplate;

    public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(Notification notification) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_NAME, notification.message());
    }

}