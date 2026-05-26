package com.notification.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.notification.event.NotificationEvent;
import com.notification.service.IdempotencyService;
import com.notification.service.NotificationPersistenceService;

@Component
public class NotificationConsumer {

	private final NotificationPersistenceService service;
	private final IdempotencyService idempotencyService;
	
	private static final Logger log=LoggerFactory.getLogger(NotificationConsumer.class);

	public NotificationConsumer(NotificationPersistenceService service, IdempotencyService idempotencyService) {

		this.service = service;
		this.idempotencyService = idempotencyService;
	}

	@KafkaListener(topics = "notification-topic", groupId = "notification-group")
	public void consume(NotificationEvent event) {

		String key = event.getRecipient() + "-" + event.getMessage();

		if (!idempotencyService.acquire(key)) {

			log.info("Duplicate skipped");;

			return;
		}

		service.save(event);

		log.info("Notification persisted");
	}
}