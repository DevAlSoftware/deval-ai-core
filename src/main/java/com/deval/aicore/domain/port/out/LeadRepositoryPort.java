package com.deval.aicore.domain.port.out;

import com.deval.aicore.domain.model.Lead;
import java.util.List;

public interface LeadRepositoryPort {
    Lead save(Lead lead);
    List<Lead> findAll();
}
