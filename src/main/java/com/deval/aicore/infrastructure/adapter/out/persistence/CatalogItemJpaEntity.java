package com.deval.aicore.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "catalog_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CatalogItemJpaEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tenantSlug;
    private String sku;
    private String name;
    private String itemType;
    private Double unitPrice;
    private Integer stockQuantity;
    @Column(length = 1000)
    private String attributesJson;
    private boolean active;
}
