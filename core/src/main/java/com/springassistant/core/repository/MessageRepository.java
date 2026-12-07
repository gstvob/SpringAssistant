package com.springassistant.core.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springassistant.core.entities.Message;

public interface MessageRepository extends JpaRepository<Message, UUID>{
    List<Message> findTop10ByConversationIdOrderByCreatedAtDesc(UUID conversationId);
}
