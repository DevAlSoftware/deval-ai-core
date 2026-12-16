package com.deval.aicore.domain.model;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Tenant {
    private Long id;
    private String slug;
    private String businessName;
    private NicheType nicheType;
    private String contactEmail;
    private String googleSheetId;
    private String webhookCallbackUrl;
    private String systemPrompt;
    private boolean active;
    private LocalDateTime createdAt;

    public void initialize() {
        this.slug = this.slug.toLowerCase().trim().replaceAll("\\s+", "-");
        this.active = true;
        this.createdAt = LocalDateTime.now();
    }
}
