package com.travel.AI_travel_agent.config;

import com.travel.AI_travel_agent.tools.FlightTools;
import com.travel.AI_travel_agent.tools.HotelTools;
import com.travel.AI_travel_agent.tools.WeatherTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
@RequiredArgsConstructor
public class AiConfig {

    private final FlightTools flightTools;
    private final HotelTools hotelTools;
    private final WeatherTools weatherTools;

    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder()
                .maxMessages(10)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, ChatMemory chatMemory) {
        return builder
                .defaultSystem("""
                    You are an AI travel planning assistant.
                    Today's date is %s.
                    Use a tool only when the user asks about flights, hotels or weather.
                    Never invent flight, hotel or weather results.
                    Say clearly when results are sample data.
                    Keep answers short and well structured.
                    """.formatted(LocalDate.now()))
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultTools(flightTools, hotelTools, weatherTools)
                .build();
    }
}