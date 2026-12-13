package com.deval.aicore.infrastructure.adapter.in.web.dto;

import com.deval.aicore.domain.model.ServiceType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LeadRequest(
    @NotBlank(message = "El nombre del cliente es obligatorio")
    String clientName,
    @NotBlank(message = "El nombre de la empresa es obligatorio")
    String companyName,
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Formato de correo inválido")
    String email,
    @NotNull(message = "El tipo de servicio es obligatorio")
    ServiceType serviceType,
    @NotBlank(message = "La descripción del requerimiento es obligatoria")
    String description
) {}
