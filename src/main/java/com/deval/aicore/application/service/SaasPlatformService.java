package com.deval.aicore.application.service;

import com.deval.aicore.domain.model.CatalogItem;
import com.deval.aicore.domain.model.Tenant;
import com.deval.aicore.domain.model.UniversalOrder;
import com.deval.aicore.domain.port.in.SaasPlatformUseCase;
import com.deval.aicore.domain.port.out.SaasRepositoryPort;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RequiredArgsConstructor
public class SaasPlatformService implements SaasPlatformUseCase {

    private final SaasRepositoryPort repository;

    @Override
    public Tenant registerTenant(Tenant tenant) {
        tenant.initialize();
        if (repository.existsTenantBySlug(tenant.getSlug())) {
            throw new IllegalStateException("El identificador de empresa ya existe: " + tenant.getSlug());
        }
        return repository.saveTenant(tenant);
    }

    @Override
    public Tenant getTenant(String slug) {
        return repository.findTenantBySlug(slug)
                .orElseThrow(() -> new IllegalArgumentException("Empresa no registrada: " + slug));
    }

    @Override
    public CatalogItem addCatalogItem(CatalogItem item) {
        getTenant(item.getTenantSlug()); // Valida aislamiento por empresa
        item.setActive(true);
        return repository.saveCatalogItem(item);
    }

    @Override
    public List<CatalogItem> getTenantCatalog(String slug) {
        getTenant(slug);
        return repository.findCatalogByTenant(slug);
    }

    @Override
    public UniversalOrder processOrder(UniversalOrder order) {
        getTenant(order.getTenantSlug());
        if ("BOOKING".equalsIgnoreCase(order.getOrderType()) && order.getScheduledDate() != null) {
            if (repository.existsBookingSlot(order.getTenantSlug(), order.getScheduledDate(), order.getScheduledTime())) {
                throw new IllegalStateException("Horario ocupado en la agenda de " + order.getTenantSlug());
            }
        }
        order.confirmOrder();
        return repository.saveOrder(order);
    }

    @Override
    public List<UniversalOrder> getTenantOrders(String slug) {
        getTenant(slug);
        return repository.findOrdersByTenant(slug);
    }
}
