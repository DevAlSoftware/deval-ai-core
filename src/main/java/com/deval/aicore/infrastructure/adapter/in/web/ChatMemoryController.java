package com.deval.aicore.infrastructure.adapter.in.web;

import com.deval.aicore.domain.model.ChatMessage;
import com.deval.aicore.domain.port.in.ChatMemoryUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/platform/tenants/{slug}/memory")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ChatMemoryController {
    private final ChatMemoryUseCase memoryUseCase;

    @PostMapping
    public ResponseEntity<ChatMessage> saveMessage(@PathVariable String slug, @RequestBody ChatMessage msg) {
        msg.setTenantSlug(slug);
        return ResponseEntity.status(HttpStatus.CREATED).body(memoryUseCase.saveMessage(msg));
    }

    @GetMapping("/{contact}")
    public ResponseEntity<List<ChatMessage>> getHistory(@PathVariable String slug, @PathVariable String contact) {
        return ResponseEntity.ok(memoryUseCase.getRecentHistory(slug, contact));
    }
}
