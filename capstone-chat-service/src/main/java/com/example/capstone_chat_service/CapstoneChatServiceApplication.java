package com.example.capstone_chat_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CapstoneChatServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CapstoneChatServiceApplication.class, args);
	}

}
