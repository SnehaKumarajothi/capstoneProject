package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

import com.example.repository.LLMQueryRepository;

@Service("chatService")
public class ChatServiceImpl implements ChatService {

    @Autowired
    private LLMQueryRepository llmQueryRepository;
    @Autowired
    private WebClient.Builder webClientBuilder;


    @Override
    public String getSQLQuery(String userPrompt) {
        System.out.println("Received user prompt: " + userPrompt);
        // trigger chat service to produce sql query
        return webClientBuilder.build()
        .post()
        .uri("http://localhost:8084/chat")
        .header("Content-Type", "text/plain")
        .bodyValue(userPrompt)
        .retrieve()
        .bodyToMono(String.class)
        .map(response -> response)
        .block();

    }

    @Override
    public List<Map<String, Object>> executeSQLQuery(String sqlQuery) {
        return  llmQueryRepository.executeSQLQuery(sqlQuery);


    }

    @Override
    public List<Map<String, Object>> getChatResponse(String userPrompt) {
        String sqlQuery = getSQLQuery(userPrompt);
        System.out.println("The produced sql query is : "+ sqlQuery);
        return executeSQLQuery(sqlQuery);
    }
}
