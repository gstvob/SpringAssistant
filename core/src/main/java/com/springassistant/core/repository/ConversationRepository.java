package com.springassistant.core.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springassistant.core.entities.Conversation;


public interface ConversationRepository extends JpaRepository<Conversation, UUID>{
    Conversation findFirstByClientId(UUID clientId);
    Optional<Conversation> findByIdAndClientId(UUID id, UUID clientId);
    List<Conversation> findFirst10ByClientId(UUID clientId);
}
