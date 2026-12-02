# WASP
## Loyalty Fintech Platform

**PAYMENTS • REWARDS • MICROSERVICES**

WASP is a cloud-native FinTech engineering project designed to demonstrate the architecture and implementation of a modern payment processing and customer rewards platform.

The platform explores distributed systems, event-driven architecture, microservices, financial transaction processing and cloud-native engineering.

## Product Vision

Build a reliable and scalable platform capable of:

- Managing customer profiles and accounts.
- Processing simulated payment transactions.
- Managing customer rewards and points.
- Maintaining auditable financial records.
- Processing business events asynchronously.
- Providing operational monitoring and observability.

## Architecture

The platform follows a domain-oriented microservices architecture.

Initial bounded contexts:

| Service | Responsibility |
|---|---|
| Customer Service | Customer profiles and account management |
| Payment Service | Payment lifecycle and payment orchestration |
| Rewards Service | Rewards calculation, accrual and redemption |
| Ledger Service | Immutable financial transaction records |
| Notification Service | Event-driven customer notifications |

Apache Kafka will support asynchronous communication between services.

PostgreSQL will provide service-owned persistence, while Redis will support selected caching use cases.

## Technology Stack

| Area | Technology |
|---|---|
| Language | Java 21 |
| Backend | Spring Boot |
| API | REST / OpenAPI |
| Messaging | Apache Kafka |
| Database | PostgreSQL |
| Cache | Redis |
| Testing | JUnit 5 / Mockito / Testcontainers |
| Containers | Docker |
| Orchestration | Kubernetes |
| Cloud | AWS |
| Observability | Prometheus / Grafana |
| CI/CD | GitHub Actions |

## Engineering Principles

- Domain-Driven Design
- Hexagonal Architecture
- Event-Driven Architecture
- Database per Service
- Idempotent payment operations
- Fault tolerance and resilience
- Automated testing
- Observability by design
- Infrastructure as Code

## Repository Structure

```text
wasp-loyalty-fintech-platform/
├── docs/
│   ├── architecture/
│   ├── decisions/
│   └── api/
├── services/
│   ├── customer-service/
│   ├── payment-service/
│   ├── rewards-service/
│   ├── ledger-service/
│   └── notification-service/
├── infrastructure/
│   ├── docker/
│   ├── kubernetes/
│   ├── aws/
│   └── monitoring/
├── scripts/
└── .github/
    └── workflows/
