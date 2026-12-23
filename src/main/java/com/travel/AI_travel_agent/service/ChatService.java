package com.travel.AI_travel_agent.service;

import lombok.RequiredArgsConstructor;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ChatService {

    private static final String SYSTEM_PROMPT = """
            You are an AI travel planning assistant.
            Today's date is %s.
            When you mention a date, copy it exactly from the tool result, including the year.
            Use a tool only when the user asks about flights, hotels or weather, or asks you to plan a trip.
            Never invent flight, hotel or weather results.
            Say clearly when results are sample data.
            Keep answers short and well structured.
            Use plain text only. Do not use Markdown such as ** or #.
            """;

    private final ChatClient chatClient;

    public String chat(String query, String conversationId) {

        return chatClient
                .prompt()
                .system(SYSTEM_PROMPT.formatted(LocalDate.now(java.time.ZoneId.of("Asia/Kolkata"))))
                .user(query)
                .advisors(a ->
                        a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content()
                .replace("**", "");
    }
}