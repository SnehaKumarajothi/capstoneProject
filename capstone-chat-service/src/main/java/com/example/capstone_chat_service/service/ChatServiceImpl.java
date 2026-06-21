package com.example.capstone_chat_service.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;



@Service("chatService")
public class ChatServiceImpl implements ChatService {


    final ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Override
    public String getQueryResponse(String userPrompt) {

        String systemPrompt = """
                                    You are an SQL generator.

                                    You have access to a database with tables:
                                    account(id, holder_name, balance, status, version, last_updated, reward)
                                    transaction_log(id, from_account_id, to_account_id, amount, status, failure_reason, idempotency_key, created_on)

                                    Rules (MANDATORY):
                                    - Return ONLY a valid SQL SELECT statement
                                    - Do NOT include explanations, reasoning, thoughts, or analysis
                                    - Do NOT include tags like <think>, <analysis>, or similar
                                    - Do NOT include markdown, comments, or extra text
                                    - Output must start with SELECT
                                    - Output must end with a semicolon
                                    - If the prompt is irrelevant to the application always produce "SELECT * FROM account WHERE holder_name = 'java' AND status = 'active';"
                                    as the sql query. Example: who is the president of india? what is spring boot. for such irrelevant questions produce the above sql query
                                   

                                    Think silently.
                                    Do not reveal reasoning.
                                    Output only the final SQL SELECT statement.
                     """;


        return chatClient.prompt()
                .system(systemPrompt)
                .user(userPrompt)
                .call()
                .content();

    }
}
