package com.springassistant.core;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.ai.chat.client.ChatClient;
// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestParam;

@RestController 
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatBuilder) {
        this.chatClient = chatBuilder.build();
    }

    @PostMapping("/chat")
    public String postMethodName(@RequestBody String entity) {
        return this.chatClient.prompt("You are a learning assistant that will help the user learn Java and Spring boot").user(entity).call().content();
    }
}
