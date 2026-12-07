package com.springassistant.core.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.springassistant.core.dto.ChatReply;
import com.springassistant.core.entities.Conversation;
import com.springassistant.core.entities.Message;
import com.springassistant.core.repository.ConversationRepository;
import com.springassistant.core.repository.MessageRepository;
import com.springassistant.core.service.ChatService;


record Chat(String message, Optional<String> conversationId ){}

@RestController 
public class ChatController {

    private ChatService chatService;
    private ConversationRepository conversationRepository;
    private MessageRepository messageRepository;

    public ChatController(ChatService chatService, ConversationRepository convoRep, MessageRepository messageRepo) { 
        this.chatService = chatService;
        this.conversationRepository = convoRep;
        this.messageRepository = messageRepo;
    }
    @PostMapping("/chat")
    public ChatReply postMethodName(@RequestHeader("X-Client-Id") String clientId, @RequestBody Chat request) {
        return chatService.chatAi(request.message(), clientId, request.conversationId());
    }
   
    @GetMapping("conversations")
    public List<Conversation> getConversations(@RequestHeader("X-Client-Id") String clientId) {
        // TODO - Validar esse clientId - não pode ser nulo e nem um UUID invalido
        return conversationRepository.findFirst10ByClientId(UUID.fromString(clientId));
    }
    
    @GetMapping("/conversations/{conversationId}/messages")
    public List<Message> getMethodName(@PathVariable String conversationId) {
        return messageRepository.findTop10ByConversationIdOrderByCreatedAtDesc(UUID.fromString(conversationId)).reversed();
    }
}
