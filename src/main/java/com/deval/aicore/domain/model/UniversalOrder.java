package com.deval.aicore.domain.model;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UniversalOrder {
    private Long id;
    private String tenantSlug;
    private String customerName;
    private String customerContact;
    private String orderType; // BOOKING, SALE_ORDER, DISPATCH
    private String itemsJson; // Detalle dinámico de productos/servicios
    private Double totalAmount;
    private String scheduledDate;
    private String scheduledTime;
    private String deliveryAddress;
    private String status;
    private LocalDateTime createdAt;

    public void confirmOrder() {
        this.status = "CONFIRMED";
        this.createdAt = LocalDateTime.now();
    }
}
