# DEVAL AI Core (`deval-ai-core`)
Microservicio central de reglas de negocio, calificación comercial y persistencia de leads B2B para **DEVAL (DevAl Software)**.

## Stack Tecnológico
* **Lenguaje:** Java 21
* **Framework:** Spring Boot 4.x (Web, Data JPA, Validation)
* **Arquitectura:** Hexagonal (Separación de Dominio e Infraestructura)
* **Base de Datos:** H2 (Desarrollo) / PostgreSQL (Producción)
* **Integración:** Orquestado mediante webhooks desde **n8n**

## Endpoints Principales
* `POST /api/v1/leads/evaluate` — Evalúa prioridad comercial, asigna cotización base y persiste el lead.
* `GET /api/v1/leads` — Consulta el historial de leads procesados.
