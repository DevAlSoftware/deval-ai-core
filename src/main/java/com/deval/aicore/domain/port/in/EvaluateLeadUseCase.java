package com.deval.aicore.domain.port.in;

import com.deval.aicore.domain.model.Lead;
import java.util.List;

public interface EvaluateLeadUseCase {
    Lead evaluateAndSave(Lead lead);
    List<Lead> getAllLeads();
}
