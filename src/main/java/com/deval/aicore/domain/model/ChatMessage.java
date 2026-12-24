package com.deval.aicore.domain.model;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ChatMessage {
    private Long id;
    private String tenantSlug;
    private String customerContact;
    private String role; // USER o ASSISTANT
    private String content;
    private LocalDateTime createdAt;

    public void stampNow() {
        this.createdAt = LocalDateTime.now();
    }
}
