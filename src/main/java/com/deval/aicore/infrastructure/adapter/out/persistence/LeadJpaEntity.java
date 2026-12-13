package com.deval.aicore.infrastructure.adapter.out.persistence;

import com.deval.aicore.domain.model.ServiceType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "leads")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String clientName;
    private String companyName;
    private String email;
    @Enumerated(EnumType.STRING)
    private ServiceType serviceType;
    @Column(length = 1000)
    private String description;
    private String priority;
    private Double estimatedBudgetUsd;
    private LocalDateTime createdAt;
}
