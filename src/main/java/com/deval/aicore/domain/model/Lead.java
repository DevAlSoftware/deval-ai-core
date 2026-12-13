package com.deval.aicore.domain.model;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lead {
    private Long id;
    private String clientName;
    private String companyName;
    private String email;
    private ServiceType serviceType;
    private String description;
    private String priority;
    private Double estimatedBudgetUsd;
    private LocalDateTime createdAt;

    public void calculateBusinessEvaluation() {
        this.createdAt = LocalDateTime.now();
        switch (this.serviceType) {
            case CLOUD_BACKEND -> {
                this.priority = "ALTA";
                this.estimatedBudgetUsd = 1500.0;
            }
            case AI_AGENT -> {
                this.priority = "ALTA";
                this.estimatedBudgetUsd = 900.0;
            }
            case AUTOMATION_N8N -> {
                this.priority = "MEDIA";
                this.estimatedBudgetUsd = 500.0;
            }
        }
    }
}
