package com.example.notification_service.controller;

import com.example.notification_service.dto.EmailRequestDto;
import com.example.notification_service.service.EmailService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/email/send")
    public ResponseEntity<String> sendEmail(@Valid @RequestBody EmailRequestDto request) {
        emailService.sendCustomEmail(request.getTo(), request.getSubject(), request.getText());
        return ResponseEntity.ok("Email sent successfully");
    }

    @PostMapping("/email/welcome")
    public ResponseEntity<String> sendWelcomeEmail(
            @RequestParam @Email String email,
            @RequestParam String name) {
        emailService.sendCreationEmail(email, name);
        return ResponseEntity.ok("Welcome email sent");
    }

    @PostMapping("/email/goodbye")
    public ResponseEntity<String> sendGoodbyeEmail(
            @RequestParam @Email String email,
            @RequestParam String name) {
        emailService.sendDeletionEmail(email, name);
        return ResponseEntity.ok("Goodbye email sent");
    }
}