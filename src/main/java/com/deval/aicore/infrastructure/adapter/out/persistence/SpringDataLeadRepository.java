package com.deval.aicore.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataLeadRepository extends JpaRepository<LeadJpaEntity, Long> {
}
