package com.deval.aicore.infrastructure.config;

import com.deval.aicore.application.service.LeadEvaluationService;
import com.deval.aicore.domain.port.in.EvaluateLeadUseCase;
import com.deval.aicore.domain.port.out.LeadRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public EvaluateLeadUseCase evaluateLeadUseCase(LeadRepositoryPort repositoryPort) {
        return new LeadEvaluationService(repositoryPort);
    }
}
