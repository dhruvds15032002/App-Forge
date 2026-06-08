package com.example.projects.app_forge.entity;

import com.example.projects.app_forge.entity.enums.MessageRole;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    ChatSession chatSession;
    String content;
    MessageRole role;
    String toolCalls; // JSON Array of Tools called
    Integer tokensUsed;

    @CreationTimestamp
    Instant createdAt;
}
