package com.deval.aicore.infrastructure.adapter.out.persistence;

import com.deval.aicore.domain.model.NicheType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "tenants")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TenantJpaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String slug;
    private String businessName;
    @Enumerated(EnumType.STRING)
    private NicheType nicheType;
    private String contactEmail;
    private String googleSheetId;
    private String webhookCallbackUrl;
    @Column(length = 1500)
    private String systemPrompt;
    private boolean active;
    private LocalDateTime createdAt;
}
