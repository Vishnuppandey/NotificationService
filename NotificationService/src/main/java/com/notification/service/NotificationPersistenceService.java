package com.notification.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.notification.entity.NotificationRequest;
import com.notification.entity.NotificationStatus;
import com.notification.event.NotificationEvent;
import com.notification.repository.NotificationRequestRepository;

@Service
public class NotificationPersistenceService {

    private final NotificationRequestRepository repository;
    private final EmailService emailService;

    public NotificationPersistenceService(
            NotificationRequestRepository repository,EmailService emailService) {

        this.repository = repository;
        this.emailService=emailService;
    }

    @Transactional
    public void save(
            NotificationEvent event) {

        NotificationRequest request =
                new NotificationRequest();

        request.setRecipient(
                event.getRecipient());

        request.setChannel(
                event.getChannel());

        request.setSubject(
                event.getSubject());

        request.setMessage(
                event.getMessage());

        request.setStatus(
                NotificationStatus.PENDING);

        int maxAttempts = 3;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            try {

                request.setRetryCount(
                        attempt - 1);

                emailService.send(
                        event.getRecipient(),
                        event.getSubject(),
                        event.getMessage());

                request.setStatus(
                        NotificationStatus.SENT);

                break;

            } catch (Exception ex) {

                request.setRetryCount(
                        attempt);

                if (attempt == maxAttempts) {

                    request.setStatus(
                            NotificationStatus.FAILED);
                }
            }
        }

        repository.save(request);
    }
}