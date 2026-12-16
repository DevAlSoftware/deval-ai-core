package com.deval.aicore.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "universal_orders")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UniversalOrderJpaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tenantSlug;
    private String customerName;
    private String customerContact;
    private String orderType;
    @Column(length = 2000)
    private String itemsJson;
    private Double totalAmount;
    private String scheduledDate;
    private String scheduledTime;
    private String deliveryAddress;
    private String status;
    private LocalDateTime createdAt;
}
