package com.deval.aicore.domain.model;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CatalogItem {
    private Long id;
    private String tenantSlug;
    private String sku;
    private String name;
    private String itemType; // PRODUCT, SERVICE
    private Double unitPrice;
    private Integer stockQuantity; // Null si es servicio ilimitado
    private String attributesJson; // Ej: {"talla":"L","color":"Negro"} o {"duracionMin":45}
    private boolean active;

    public void deductStock(int quantity) {
        if ("PRODUCT".equalsIgnoreCase(this.itemType) && this.stockQuantity != null) {
            if (this.stockQuantity < quantity) {
                throw new IllegalStateException("Stock insuficiente para SKU: " + this.sku);
            }
            this.stockQuantity -= quantity;
        }
    }
}
