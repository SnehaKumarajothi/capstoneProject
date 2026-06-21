package com.example.capstone_EmailService.service;


import com.example.capstone_EmailService.dto.EmailRequestDto;

public interface EmailService {

    public void sendEmail(EmailRequestDto emailRequestDto);
    
    public void sendEmailFromkafka(String message);
}
