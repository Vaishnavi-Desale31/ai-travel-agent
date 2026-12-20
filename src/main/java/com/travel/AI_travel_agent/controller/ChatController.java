package com.travel.AI_travel_agent.controller;

import com.travel.AI_travel_agent.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ResponseEntity<String> chat(@RequestHeader("Conversation_ID") String conversationId,
                                          @RequestBody String message){
        return ResponseEntity.ok(chatService.chat(message, conversationId));
    }
}
