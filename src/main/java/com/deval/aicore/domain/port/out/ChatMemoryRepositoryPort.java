package com.deval.aicore.domain.port.out;

import com.deval.aicore.domain.model.ChatMessage;
import java.util.List;

public interface ChatMemoryRepositoryPort {
    ChatMessage save(ChatMessage message);
    List<ChatMessage> findTop6ByTenantSlugAndCustomerContactOrderByCreatedAtDesc(String tenantSlug, String customerContact);
}
