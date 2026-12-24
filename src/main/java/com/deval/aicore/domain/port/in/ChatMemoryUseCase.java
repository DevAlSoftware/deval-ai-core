package com.deval.aicore.domain.port.in;

import com.deval.aicore.domain.model.ChatMessage;
import java.util.List;

public interface ChatMemoryUseCase {
    ChatMessage saveMessage(ChatMessage message);
    List<ChatMessage> getRecentHistory(String tenantSlug, String customerContact);
}
