package com.deval.aicore.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SpringDataCatalogRepository extends JpaRepository<CatalogItemJpaEntity, Long> {
    List<CatalogItemJpaEntity> findByTenantSlugAndActiveTrue(String tenantSlug);
}
