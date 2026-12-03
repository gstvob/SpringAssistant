package com.springassistant.core.service;

import com.springassistant.core.entities.Conversation;
import com.springassistant.core.entities.Message;
import com.springassistant.core.repository.ConversationRepository;
import com.springassistant.core.repository.MessageRepository;
import java.util.Optional;
import java.util.UUID;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

@Service 
public class ChatService {
    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatBuilder, ConversationRepository conversationRepository, MessageRepository messageRepository) {
        chatClient = chatBuilder.build();
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
    }

    public String chatAi(String message, Optional<String> clientId) {
        // TODO - Ver uma forma de pegar o "titulo da conversa"
        var convo = clientId.isPresent() ? conversationRepository.findFirstByClientId(UUID.fromString(clientId.get())) :
                                                        conversationRepository.save(new Conversation(UUID.randomUUID(), message.substring(0, 10)));

        messageRepository.save(new Message(convo, Message.Role.USER, message));
        ChatResponse chatResponse = this.chatClient.prompt("You are a learning assistant that will help the user learn Java and Spring boot").user(message).call().chatResponse();
        String aiResponse = chatResponse.getResult().getOutput().getText();
        messageRepository.save(new Message(convo, Message.Role.ASSISTANT, aiResponse));

        return aiResponse;
    }
}
