package com.example.capstone_chat_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.capstone_chat_service.service.ChatServiceImpl;

import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class LLMController {

    @Autowired
    private ChatServiceImpl chatService;
    

    @PostMapping(value = "/chat", consumes = "text/plain")
    public ResponseEntity<String> chatWithLLM(@RequestBody String userPrompt) {

        System.out.println("Received user prompt: " + userPrompt);
        String response = chatService.getQueryResponse(userPrompt);
        System.out.println("Response from LLM: " + response);
        
        
        return ResponseEntity.ok(response);
    }
    
}
