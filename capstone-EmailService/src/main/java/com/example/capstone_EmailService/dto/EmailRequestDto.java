package com.example.capstone_EmailService.dto;


public record EmailRequestDto(String toAddress, String subject, String body) {
}