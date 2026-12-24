package com.deval.aicore.infrastructure.config;

import com.deval.aicore.application.service.*;
import com.deval.aicore.domain.port.in.*;
import com.deval.aicore.domain.port.out.*;
import org.springframework.context.annotation.*;

@Configuration
public class BeanConfiguration {
    @Bean public EvaluateLeadUseCase evaluateLeadUseCase(LeadRepositoryPort r) { return new LeadEvaluationService(r); }
    @Bean public SaasPlatformUseCase saasPlatformUseCase(SaasRepositoryPort r) { return new SaasPlatformService(r); }
    @Bean public ChatMemoryUseCase chatMemoryUseCase(ChatMemoryRepositoryPort r) { return new ChatMemoryService(r); }
}
