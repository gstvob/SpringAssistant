package com.springassistant.core.service;

import com.springassistant.core.dto.ChatReply;
import com.springassistant.core.entities.Conversation;
import com.springassistant.core.entities.Message;
import com.springassistant.core.repository.ConversationRepository;
import com.springassistant.core.repository.MessageRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.UserMessage;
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

    private List<org.springframework.ai.chat.messages.Message> toPromptMessages(List<Message> history) {
        return history.stream()
                .<org.springframework.ai.chat.messages.Message>map(m ->
                        m.getRole() == Message.Role.USER
                                ? new UserMessage(m.getContent())
                                : new AssistantMessage(m.getContent()))
                .toList();
    }

    public ChatReply chatAi(String message, String clientId, Optional<String> conversationId) {

        // TODO - 
        // Conversation ID pode não vir nulo, mas pode ser um UUID invalido - Tem que tratar isso (Não deixar acontecer mesmo - só mudar o erro)
        // Verificar todos os outros cenários relacionados com o conversation ID aqui
        // O titulo, se a primeira mensagem for curta, vai da erro 500. De repente pedir pra IA sumarizar a primeira mensagem e surgiu com um titulo?
        // 
        var convo = conversationId.isPresent() ? conversationRepository.getReferenceById(UUID.fromString(conversationId.get())) :
                                                        conversationRepository.save(new Conversation(UUID.fromString(clientId), message.substring(0, 10)));

        List<org.springframework.ai.chat.messages.Message> messages = toPromptMessages(messageRepository.findTop10ByConversationIdOrderByCreatedAtDesc(convo.getId()));
        ChatResponse chatResponse = this.chatClient
                                        .prompt("You are a learning assistant that will help the user learn Java and Spring boot")
                                        .messages(messages.reversed())
                                        .user(message).call().chatResponse();
        String aiResponse = chatResponse.getResult().getOutput().getText();
        
        messageRepository.save(new Message(convo, Message.Role.USER, message));
        messageRepository.save(new Message(convo, Message.Role.ASSISTANT, aiResponse));

        return new ChatReply(convo.getId().toString(), aiResponse);
    }
}
