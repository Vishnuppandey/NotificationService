package com.notification.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.notification.entity.NotificationChannel;
import com.notification.entity.NotificationRequest;
import com.notification.repository.NotificationRequestRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final NotificationRequestRepository repository;

    public DataSeeder(NotificationRequestRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        if (repository.count() > 0) {
            return;
        }

        NotificationRequest request =
                new NotificationRequest();

        request.setRecipient("test@mail.com");
        request.setChannel(NotificationChannel.EMAIL);
        request.setSubject("Test");
        request.setMessage("Notification service started");

        repository.save(request);

        System.out.println("Seed data inserted");
    }
}