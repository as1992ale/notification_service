package com.example.notification_service.service.impl;

import com.example.notification_service.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public void sendCreationEmail(String toEmail, String name) {
        String subject = "Добро пожаловать!";
        String text = String.format(
                "Здравствуйте, %s! Ваш аккаунт на сайте был успешно создан.",
                name
        );
        sendEmail(toEmail, subject, text);
    }

    @Override
    public void sendDeletionEmail(String toEmail, String name) {
        String subject = "Аккаунт удалён";
        String text = String.format(
                "Здравствуйте, %s! Ваш аккаунт был удалён.",
                name
        );
        sendEmail(toEmail, subject, text);
    }

    @Override
    public void sendCustomEmail(String toEmail, String subject, String text) {
        sendEmail(toEmail, subject, text);
    }

    private void sendEmail(String toEmail, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject(subject);
            message.setText(text);

            mailSender.send(message);
            log.info("Email sent to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send email to: {}", toEmail, e);
            throw new RuntimeException("Failed to send email: " + e.getMessage());
        }
    }
}