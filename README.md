# Unified Ticket Integration — mock project

Mock project for a diploma thesis: it reproduces the architecture of a ticketing
platform that integrates seven external partners behind a single unified API
(an Anti-Corruption Layer with per-provider adapters), a client-facing BFF with
feature toggles, and tooling that contrasts this design with point-to-point
integration.

Each service is an independent Gradle project (Kotlin + Spring Boot).

## Layout

| Project | Port | Purpose |
|---|---|---|
| `partner-mocks/` | 8081 | Simulators of the seven partner APIs (REST/JSON; Kassir — XML/SOAP envelope) with seed data covering edge cases |
| `partner-gateway/` | 8082 | Anti-Corruption Layer: the unified contract, one adapter per provider, `x-origin-app-name` handling, external call metrics |
| `ticket-service/` | 8083 | Backend for Frontend: client-type branching, feature toggles, pricing, availability, orders |
| `evaluation/baseline-client/` | 8084 | Legacy point-to-point integration ("the world before isolation") used by comparison scenarios |
| `evaluation/demo-runner/` | 8085 | Orchestrator of the demonstration scenarios (D1–D6) and report generator |

## Running

```bash
cd partner-mocks && ./gradlew bootRun        # terminal 1
cd partner-gateway && ./gradlew bootRun      # terminal 2
cd ticket-service && ./gradlew bootRun       # terminal 3
```

JDK 21 is required.
