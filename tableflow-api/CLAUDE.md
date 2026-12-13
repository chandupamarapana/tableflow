# TableFlow API

Restaurant POS backend (single restaurant). Java 21, Spring Boot 4, Maven.

## Rules
- Layered: controller -> service -> repository. No business logic in controllers.
- Controllers return DTOs (Java records), never entities.
- Constructor injection only, no field @Autowired.
- Never build SQL with string concatenation.
- Money is always BigDecimal, never double.
- Every new endpoint gets a test.
- Explain what you changed and why after each task. I am learning; keep it simple.