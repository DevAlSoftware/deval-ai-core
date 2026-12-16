package com.deval.aicore.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SpringDataTenantRepository extends JpaRepository<TenantJpaEntity, Long> {
    boolean existsBySlug(String slug);
    Optional<TenantJpaEntity> findBySlug(String slug);
}
