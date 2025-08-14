package com.micro.sender.controller;

import com.micro.sender.dto.Notification;
import com.micro.sender.service.MessageProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
@Slf4j
public class NotificationController {

    private final MessageProducer messageProducer;

    public NotificationController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @PostMapping
    public ResponseEntity<String> publishNotification(@RequestBody Notification notification) {
        log.info("Notification request for user : {}", notification.user());
        messageProducer.sendMessage(notification);
        return new ResponseEntity<>("Notification pushed to Queue", HttpStatus.OK);

    }

}
