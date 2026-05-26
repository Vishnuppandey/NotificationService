package com.notification.event;

import com.notification.entity.NotificationChannel;

public class NotificationEvent {

    private String recipient;

    private NotificationChannel channel;

    private String subject;

    private String message;

    public NotificationEvent() {
    }

    public NotificationEvent(
            String recipient,
            NotificationChannel channel,
            String subject,
            String message) {

        this.recipient = recipient;
        this.channel = channel;
        this.subject = subject;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public NotificationChannel getChannel() {
        return channel;
    }

    public String getSubject() {
        return subject;
    }

    public String getMessage() {
        return message;
    }
}