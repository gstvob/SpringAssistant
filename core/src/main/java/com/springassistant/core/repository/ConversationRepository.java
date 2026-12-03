package com.springassistant.core.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springassistant.core.entities.Conversation;


public interface ConversationRepository extends JpaRepository<Conversation, UUID>{
    Conversation findFirstByClientId(UUID clientId);

}
