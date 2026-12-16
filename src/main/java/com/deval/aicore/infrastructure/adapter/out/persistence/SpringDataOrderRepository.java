package com.deval.aicore.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SpringDataOrderRepository extends JpaRepository<UniversalOrderJpaEntity, Long> {
    boolean existsByTenantSlugAndScheduledDateAndScheduledTime(String tenantSlug, String scheduledDate, String scheduledTime);
    List<UniversalOrderJpaEntity> findByTenantSlug(String tenantSlug);
}
