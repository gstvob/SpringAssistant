package com.springassistant.core;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name="Conversation")
public class Conversation {

    @Id 
    @GeneratedValue
    private long id;

    private String conversationId;


    public String getConversationId() {
        return this.conversationId;
    }   

    public long getId() {
        return this.id;
    }
}
