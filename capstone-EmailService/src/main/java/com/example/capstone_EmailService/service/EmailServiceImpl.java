package com.example.capstone_EmailService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.capstone_EmailService.dto.EmailRequestDto;

@Service("emailService")
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendEmail(EmailRequestDto emailRequestDto) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("snehaKumarajothi@gmail.com");
        mailMessage.setTo(emailRequestDto.toAddress());
        mailMessage.setSubject(emailRequestDto.subject());  
        mailMessage.setText(emailRequestDto.body());
        
        mailSender.send(mailMessage);

        System.out.println("Mail Sent Successfully...");
    }

    @Override
    @KafkaListener(topics = "capstone-topic", groupId = "capstone-group")
    public void sendEmailFromkafka(String message) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("snehaKumarajothi@gmail.com");
        mailMessage.setTo("sneha2210915@ssn.edu.in");
        mailMessage.setSubject("capstone-project-kafka-email");  
        mailMessage.setText(message);
        
        mailSender.send(mailMessage);

        System.out.println("Mail Sent from kafka Successfully...");
    }
    
}
