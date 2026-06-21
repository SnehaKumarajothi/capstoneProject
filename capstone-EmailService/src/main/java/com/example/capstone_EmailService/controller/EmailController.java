package com.example.capstone_EmailService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.capstone_EmailService.dto.EmailRequestDto;
import com.example.capstone_EmailService.service.EmailService;

@RestController
@RequestMapping("/mail")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendMail(
            @RequestBody EmailRequestDto emailRequestDto) {

        emailService.sendEmail(emailRequestDto);
        return "Mail Sent Successfully";
    }
}
