package com.example.EmailScheduleApplication.controller;

import com.example.EmailScheduleApplication.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {
    @Autowired
    private EmailService emailService;

    @GetMapping("/send")
    public String sendMail() {
        emailService.sendSimpleMail("nikhilbiradar878@gmail.com", "Spring Boot Email Notification - Test",
                "Hello Nikhil,\n\n" +
                        "This is a test email sent from our Spring Boot application.\n\n" +
                        "Best regards,\n" +
                        "Nikita Dhangar");
        return "Mail send successfully";
    }
}

