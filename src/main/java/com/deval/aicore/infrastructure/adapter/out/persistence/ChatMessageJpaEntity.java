package com.deval.aicore.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "chat_messages")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ChatMessageJpaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tenantSlug;
    private String customerContact;
    private String role;
    @Column(length = 2000)
    private String content;
    private LocalDateTime createdAt;
}
