package com.example.notification_service.consumer;

import com.example.notification_service.dto.UserEventDto;
import com.example.notification_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserEventConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = "aston-user-events", groupId = "notification-group")
    public void consumeUserEvent(UserEventDto event) {
        log.info("Received event: {}", event);

        switch (event.getEventType()) {
            case "CREATED":
                emailService.sendCreationEmail(event.getEmail(), event.getName());
                break;
            case "DELETED":
                emailService.sendDeletionEmail(event.getEmail(), event.getName());
                break;
            default:
                log.warn("Unknown event type: {}", event.getEventType());
        }
    }
}