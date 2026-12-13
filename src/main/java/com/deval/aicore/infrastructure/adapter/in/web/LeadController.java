package com.deval.aicore.infrastructure.adapter.in.web;

import com.deval.aicore.domain.model.Lead;
import com.deval.aicore.domain.port.in.EvaluateLeadUseCase;
import com.deval.aicore.infrastructure.adapter.in.web.dto.LeadRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/leads")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LeadController {

    private final EvaluateLeadUseCase evaluateLeadUseCase;

    @PostMapping("/evaluate")
    public ResponseEntity<Lead> evaluateLead(@Valid @RequestBody LeadRequest request) {
        Lead domainLead = Lead.builder()
                .clientName(request.clientName())
                .companyName(request.companyName())
                .email(request.email())
                .serviceType(request.serviceType())
                .description(request.description())
                .build();

        return ResponseEntity.ok(evaluateLeadUseCase.evaluateAndSave(domainLead));
    }

    @GetMapping
    public ResponseEntity<List<Lead>> listLeads() {
        return ResponseEntity.ok(evaluateLeadUseCase.getAllLeads());
    }
}
