package com.example.capstone_kafka_producer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProducerService {
    
    @Autowired
    KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessageToConsumer(String message) {
        kafkaTemplate.send("capstone-topic", message);
    }
}
