package com.example.service;

import java.util.List;
import java.util.Map;

public interface ChatService {

    public List<Map<String, Object>> getChatResponse(String userPrompt);

    public List<Map<String, Object>> executeSQLQuery(String sqlQuery);

    public String getSQLQuery(String userPrompt);



}
