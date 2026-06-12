# AGENTS.md

This project uses Codex as a code reviewer, test case reviewer, and failure scenario reviewer.

Codex is not used as an automatic full-project generator.

## Rules

- Controller must not return JPA Entity directly.
- Controller must use Request/Response DTOs.
- Transaction boundaries must be placed in the Service layer.
- Payment status changes must happen only through Payment domain methods.
- PaymentHistory must be saved whenever Payment status changes.
- Payment amount and settlement result must not be cached in Redis.
- Redis is used only for Store/Menu query caching and Payment idempotency keys.
- Kafka events must be treated as at-least-once delivery.
- Settlement processing must use eventId-based duplicate handling.
- Core domain changes must include tests.
- Explain the problem and reason before modifying code.
- Lombok must not be used.
- JPA Entity must be written as class.
- Request DTO, Response DTO, and Event DTO must be written as record.
- Entity must not expose setters.
- JPA Entity must have a protected no-args constructor.
- Static factory methods are preferred for creation logic.