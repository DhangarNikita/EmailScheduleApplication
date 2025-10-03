package com.example.EmailScheduleApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    @Value("${spring.mail.username}")
    public String fromEmailId;

    public void sendSimpleMail(String toEmail, String subject, String body) {
        SimpleMailMessage massage = new SimpleMailMessage();
        massage.setTo(toEmail);
        massage.setSubject(subject);
        massage.setText(body);
        massage.setFrom(fromEmailId);

        javaMailSender.send(massage);
    }
}

