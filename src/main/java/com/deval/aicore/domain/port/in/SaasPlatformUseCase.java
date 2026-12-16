package com.deval.aicore.domain.port.in;

import com.deval.aicore.domain.model.CatalogItem;
import com.deval.aicore.domain.model.Tenant;
import com.deval.aicore.domain.model.UniversalOrder;
import java.util.List;

public interface SaasPlatformUseCase {
    Tenant registerTenant(Tenant tenant);
    Tenant getTenant(String slug);
    CatalogItem addCatalogItem(CatalogItem item);
    List<CatalogItem> getTenantCatalog(String slug);
    UniversalOrder processOrder(UniversalOrder order);
    List<UniversalOrder> getTenantOrders(String slug);
}
