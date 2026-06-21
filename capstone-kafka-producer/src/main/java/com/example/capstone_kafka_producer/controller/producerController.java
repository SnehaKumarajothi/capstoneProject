package com.example.capstone_kafka_producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.capstone_kafka_producer.service.ProducerService;

@RestController
public class producerController {

    @Autowired
    private ProducerService producerService;
    
    @PostMapping("/sendMessage")
    public String hello(@RequestBody String message) {
        producerService.sendMessageToConsumer(message);
        return "Message sent to Kafka topic successfully";
    }
}



