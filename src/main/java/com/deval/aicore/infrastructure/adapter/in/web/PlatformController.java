package com.deval.aicore.infrastructure.adapter.in.web;

import com.deval.aicore.domain.model.*;
import com.deval.aicore.domain.port.in.SaasPlatformUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/platform")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PlatformController {
    private final SaasPlatformUseCase platformUseCase;

    @PostMapping("/tenants")
    public ResponseEntity<?> createTenant(@RequestBody Tenant tenant) {
        try { return ResponseEntity.status(HttpStatus.CREATED).body(platformUseCase.registerTenant(tenant)); }
        catch (IllegalStateException e) { return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage())); }
    }

    @GetMapping("/tenants/{slug}")
    public ResponseEntity<?> getTenant(@PathVariable String slug) {
        try { return ResponseEntity.ok(platformUseCase.getTenant(slug)); }
        catch (IllegalArgumentException e) { return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage())); }
    }

    @PostMapping("/tenants/{slug}/catalog")
    public ResponseEntity<?> addItem(@PathVariable String slug, @RequestBody CatalogItem item) {
        item.setTenantSlug(slug);
        return ResponseEntity.status(HttpStatus.CREATED).body(platformUseCase.addCatalogItem(item));
    }

    @GetMapping("/tenants/{slug}/catalog")
    public ResponseEntity<?> listCatalog(@PathVariable String slug) {
        return ResponseEntity.ok(platformUseCase.getTenantCatalog(slug));
    }

    @PostMapping("/tenants/{slug}/orders")
    public ResponseEntity<?> createOrder(@PathVariable String slug, @RequestBody UniversalOrder order) {
        try {
            order.setTenantSlug(slug);
            return ResponseEntity.status(HttpStatus.CREATED).body(platformUseCase.processOrder(order));
        } catch (IllegalStateException e) { return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage())); }
        catch (IllegalArgumentException e) { return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage())); }
    }

    @GetMapping("/tenants/{slug}/orders")
    public ResponseEntity<?> listOrders(@PathVariable String slug) {
        return ResponseEntity.ok(platformUseCase.getTenantOrders(slug));
    }
}
