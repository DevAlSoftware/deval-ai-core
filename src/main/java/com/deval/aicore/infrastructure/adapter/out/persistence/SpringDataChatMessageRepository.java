package com.deval.aicore.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SpringDataChatMessageRepository extends JpaRepository<ChatMessageJpaEntity, Long> {
    List<ChatMessageJpaEntity> findTop6ByTenantSlugAndCustomerContactOrderByCreatedAtDesc(String tenantSlug, String customerContact);
}
