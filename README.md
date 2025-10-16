# Wellness AI Platform — Dev Skeleton

- Java services (Spring Boot 3, Maven multi-module)
- Python services (FastAPI)
- Infra for local dev: Postgres, Redis, Kafka
- GraphQL BFF + API Gateway
- Shared DTOs/utilities

## Start infra
docker compose up -d

## Run services
- Java (IntelliJ): import `java-services/pom.xml`, run each app
- Python: `uvicorn app.main:app --reload --port 9001` (per service)

## GraphQL test (via Gateway)
POST http://localhost:8089/graphql
Headers: x-org: acme
Query:
{
  profile(userId: "u1") { userId gender activityLevel }
}
