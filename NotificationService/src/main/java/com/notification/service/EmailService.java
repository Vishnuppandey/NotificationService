package com.notification.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(
            JavaMailSender mailSender) {

        this.mailSender = mailSender;
    }

    public void send(
            String to,
            String subject,
            String body) {

        try {

            System.out.println("EMAIL START");

            SimpleMailMessage mail =
                    new SimpleMailMessage();

            mail.setFrom("test@notification.com");
            mail.setTo(to);
            mail.setSubject(subject);
            mail.setText(body);

            mailSender.send(mail);

            System.out.println("EMAIL SENT");

        } catch (Exception ex) {

            ex.printStackTrace();

            throw ex;
        }
    }
}