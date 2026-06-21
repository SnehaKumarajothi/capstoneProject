package com.example.capstone_APIRegistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class CapstoneApiRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(CapstoneApiRegistryApplication.class, args);
	}

}
