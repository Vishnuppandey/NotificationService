package com.notification.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.notification.event.NotificationEvent;

@Component
public class NotificationProducer {

    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;

    public NotificationProducer(
            KafkaTemplate<String, NotificationEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(NotificationEvent event) {

        kafkaTemplate.send(
                "notification-topic",
                event
        );
    }
}