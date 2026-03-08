package com.example.notification_service.service;

public interface EmailService {
    void sendCreationEmail(String toEmail, String name);
    void sendDeletionEmail(String toEmail, String name);
    void sendCustomEmail(String toEmail, String subject, String text);
}