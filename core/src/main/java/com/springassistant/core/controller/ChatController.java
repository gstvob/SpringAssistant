package com.springassistant.core.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


import com.springassistant.core.service.ChatService;

record ChatRequest(String message, Optional<String> clientId){}

@RestController 
public class ChatController {

    private ChatService chatService;

    public ChatController(ChatService chatService) {   // this is what fills it
        this.chatService = chatService;
    }
    @PostMapping("/chat")
    public String postMethodName(@RequestBody ChatRequest request) {
        return chatService.chatAi(request.message(), request.clientId());
    }
}
