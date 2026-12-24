package com.deval.aicore.infrastructure.adapter.out.persistence;

import com.deval.aicore.domain.model.ChatMessage;
import com.deval.aicore.domain.port.out.ChatMemoryRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component @RequiredArgsConstructor
public class ChatMemoryPersistenceAdapter implements ChatMemoryRepositoryPort {
    private final SpringDataChatMessageRepository jpa;

    @Override
    public ChatMessage save(ChatMessage m) {
        ChatMessageJpaEntity s = jpa.save(ChatMessageJpaEntity.builder()
                .tenantSlug(m.getTenantSlug()).customerContact(m.getCustomerContact())
                .role(m.getRole()).content(m.getContent()).createdAt(m.getCreatedAt()).build());
        m.setId(s.getId());
        return m;
    }

    @Override
    public List<ChatMessage> findTop6ByTenantSlugAndCustomerContactOrderByCreatedAtDesc(String slug, String contact) {
        return new ArrayList<>(jpa.findTop6ByTenantSlugAndCustomerContactOrderByCreatedAtDesc(slug, contact)
                .stream().map(e -> ChatMessage.builder()
                        .id(e.getId()).tenantSlug(e.getTenantSlug()).customerContact(e.getCustomerContact())
                        .role(e.getRole()).content(e.getContent()).createdAt(e.getCreatedAt()).build())
                .toList());
    }
}
