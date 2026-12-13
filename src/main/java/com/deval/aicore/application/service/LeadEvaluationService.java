package com.deval.aicore.application.service;

import com.deval.aicore.domain.model.Lead;
import com.deval.aicore.domain.port.in.EvaluateLeadUseCase;
import com.deval.aicore.domain.port.out.LeadRepositoryPort;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RequiredArgsConstructor
public class LeadEvaluationService implements EvaluateLeadUseCase {

    private final LeadRepositoryPort repositoryPort;

    @Override
    public Lead evaluateAndSave(Lead lead) {
        lead.calculateBusinessEvaluation();
        return repositoryPort.save(lead);
    }

    @Override
    public List<Lead> getAllLeads() {
        return repositoryPort.findAll();
    }
}
