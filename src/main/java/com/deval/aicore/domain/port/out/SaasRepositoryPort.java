package com.deval.aicore.domain.port.out;

import com.deval.aicore.domain.model.CatalogItem;
import com.deval.aicore.domain.model.Tenant;
import com.deval.aicore.domain.model.UniversalOrder;
import java.util.List;
import java.util.Optional;

public interface SaasRepositoryPort {
    boolean existsTenantBySlug(String slug);
    Optional<Tenant> findTenantBySlug(String slug);
    Tenant saveTenant(Tenant tenant);
    CatalogItem saveCatalogItem(CatalogItem item);
    List<CatalogItem> findCatalogByTenant(String slug);
    boolean existsBookingSlot(String slug, String date, String time);
    UniversalOrder saveOrder(UniversalOrder order);
    List<UniversalOrder> findOrdersByTenant(String slug);
}
