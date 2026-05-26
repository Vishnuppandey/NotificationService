package com.notification.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification.entity.NotificationRequest;

public interface NotificationRequestRepository
        extends JpaRepository<NotificationRequest, UUID> {

}