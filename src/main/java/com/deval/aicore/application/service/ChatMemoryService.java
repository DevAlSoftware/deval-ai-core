package com.deval.aicore.application.service;

import com.deval.aicore.domain.model.ChatMessage;
import com.deval.aicore.domain.port.in.ChatMemoryUseCase;
import com.deval.aicore.domain.port.out.ChatMemoryRepositoryPort;
import lombok.RequiredArgsConstructor;
import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
public class ChatMemoryService implements ChatMemoryUseCase {
    private final ChatMemoryRepositoryPort repository;

    @Override
    public ChatMessage saveMessage(ChatMessage message) {
        message.stampNow();
        return repository.save(message);
    }

    @Override
    public List<ChatMessage> getRecentHistory(String tenantSlug, String customerContact) {
        List<ChatMessage> recent = repository.findTop6ByTenantSlugAndCustomerContactOrderByCreatedAtDesc(tenantSlug, customerContact);
        Collections.reverse(recent); // Orden cronológico antiguo -> reciente
        return recent;
    }
}
