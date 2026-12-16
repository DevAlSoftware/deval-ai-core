package com.deval.aicore.infrastructure.adapter.out.persistence;

import com.deval.aicore.domain.model.*;
import com.deval.aicore.domain.port.out.SaasRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.*;

@Component @RequiredArgsConstructor
public class SaasPersistenceAdapter implements SaasRepositoryPort {
    private final SpringDataTenantRepository tenantJpa;
    private final SpringDataCatalogRepository catalogJpa;
    private final SpringDataOrderRepository orderJpa;

    @Override public boolean existsTenantBySlug(String slug) { return tenantJpa.existsBySlug(slug); }

    @Override public Optional<Tenant> findTenantBySlug(String slug) {
        return tenantJpa.findBySlug(slug).map(e -> Tenant.builder()
                .id(e.getId()).slug(e.getSlug()).businessName(e.getBusinessName()).nicheType(e.getNicheType())
                .contactEmail(e.getContactEmail()).googleSheetId(e.getGoogleSheetId())
                .webhookCallbackUrl(e.getWebhookCallbackUrl()).systemPrompt(e.getSystemPrompt())
                .active(e.isActive()).createdAt(e.getCreatedAt()).build());
    }

    @Override public Tenant saveTenant(Tenant t) {
        TenantJpaEntity s = tenantJpa.save(TenantJpaEntity.builder()
                .id(t.getId()).slug(t.getSlug()).businessName(t.getBusinessName()).nicheType(t.getNicheType())
                .contactEmail(t.getContactEmail()).googleSheetId(t.getGoogleSheetId())
                .webhookCallbackUrl(t.getWebhookCallbackUrl()).systemPrompt(t.getSystemPrompt())
                .active(t.isActive()).createdAt(t.getCreatedAt()).build());
        t.setId(s.getId());
        return t;
    }

    @Override public CatalogItem saveCatalogItem(CatalogItem i) {
        CatalogItemJpaEntity s = catalogJpa.save(CatalogItemJpaEntity.builder()
                .id(i.getId()).tenantSlug(i.getTenantSlug()).sku(i.getSku()).name(i.getName())
                .itemType(i.getItemType()).unitPrice(i.getUnitPrice()).stockQuantity(i.getStockQuantity())
                .attributesJson(i.getAttributesJson()).active(i.isActive()).build());
        i.setId(s.getId());
        return i;
    }

    @Override public List<CatalogItem> findCatalogByTenant(String slug) {
        return catalogJpa.findByTenantSlugAndActiveTrue(slug).stream().map(e -> CatalogItem.builder()
                .id(e.getId()).tenantSlug(e.getTenantSlug()).sku(e.getSku()).name(e.getName())
                .itemType(e.getItemType()).unitPrice(e.getUnitPrice()).stockQuantity(e.getStockQuantity())
                .attributesJson(e.getAttributesJson()).active(e.isActive()).build()).toList();
    }

    @Override public boolean existsBookingSlot(String slug, String date, String time) {
        return orderJpa.existsByTenantSlugAndScheduledDateAndScheduledTime(slug, date, time);
    }

    @Override public UniversalOrder saveOrder(UniversalOrder o) {
        UniversalOrderJpaEntity s = orderJpa.save(UniversalOrderJpaEntity.builder()
                .id(o.getId()).tenantSlug(o.getTenantSlug()).customerName(o.getCustomerName())
                .customerContact(o.getCustomerContact()).orderType(o.getOrderType()).itemsJson(o.getItemsJson())
                .totalAmount(o.getTotalAmount()).scheduledDate(o.getScheduledDate()).scheduledTime(o.getScheduledTime())
                .deliveryAddress(o.getDeliveryAddress()).status(o.getStatus()).createdAt(o.getCreatedAt()).build());
        o.setId(s.getId());
        return o;
    }

    @Override public List<UniversalOrder> findOrdersByTenant(String slug) {
        return orderJpa.findByTenantSlug(slug).stream().map(e -> UniversalOrder.builder()
                .id(e.getId()).tenantSlug(e.getTenantSlug()).customerName(e.getCustomerName())
                .customerContact(e.getCustomerContact()).orderType(e.getOrderType()).itemsJson(e.getItemsJson())
                .totalAmount(e.getTotalAmount()).scheduledDate(e.getScheduledDate()).scheduledTime(e.getScheduledTime())
                .deliveryAddress(e.getDeliveryAddress()).status(e.getStatus()).createdAt(e.getCreatedAt()).build()).toList();
    }
}
