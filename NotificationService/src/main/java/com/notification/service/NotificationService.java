package com.notification.service;

import org.springframework.stereotype.Service;

import com.notification.dto.NotificationRequestDto;
import com.notification.dto.NotificationResponseDto;
import com.notification.event.NotificationEvent;
import com.notification.producer.NotificationProducer;

@Service
public class NotificationService {

    private final NotificationProducer producer;

    public NotificationService(
    		NotificationProducer producer) {
        this.producer=producer;
    }

    public NotificationResponseDto create(
            NotificationRequestDto dto) {

        NotificationEvent event =
                new NotificationEvent(
                        dto.getRecipient(),
                        dto.getChannel(),
                        dto.getSubject(),
                        dto.getMessage()
                );

        producer.publish(event);

        return new NotificationResponseDto(
                null,
                "QUEUED"
        );

    }
}