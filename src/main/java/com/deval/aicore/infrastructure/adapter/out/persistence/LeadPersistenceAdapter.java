package com.deval.aicore.infrastructure.adapter.out.persistence;

import com.deval.aicore.domain.model.Lead;
import com.deval.aicore.domain.port.out.LeadRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@RequiredArgsConstructor
public class LeadPersistenceAdapter implements LeadRepositoryPort {

    private final SpringDataLeadRepository jpaRepository;

    @Override
    public Lead save(Lead lead) {
        LeadJpaEntity entity = toEntity(lead);
        LeadJpaEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public List<Lead> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    private LeadJpaEntity toEntity(Lead domain) {
        return LeadJpaEntity.builder()
                .id(domain.getId())
                .clientName(domain.getClientName())
                .companyName(domain.getCompanyName())
                .email(domain.getEmail())
                .serviceType(domain.getServiceType())
                .description(domain.getDescription())
                .priority(domain.getPriority())
                .estimatedBudgetUsd(domain.getEstimatedBudgetUsd())
                .createdAt(domain.getCreatedAt())
                .build();
    }

    private Lead toDomain(LeadJpaEntity entity) {
        return Lead.builder()
                .id(entity.getId())
                .clientName(entity.getClientName())
                .companyName(entity.getCompanyName())
                .email(entity.getEmail())
                .serviceType(entity.getServiceType())
                .description(entity.getDescription())
                .priority(entity.getPriority())
                .estimatedBudgetUsd(entity.getEstimatedBudgetUsd())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
