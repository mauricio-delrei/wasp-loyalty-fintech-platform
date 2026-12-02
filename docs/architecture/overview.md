# WASP — System Architecture Overview

## 1. Architectural Vision

WASP follows a domain-oriented microservices architecture.

Each service owns its business capabilities and data. Services communicate synchronously through REST APIs when an immediate response is required and asynchronously through Apache Kafka for event-driven workflows.

## 2. Initial Microservices

### Customer Service
Responsible for customer profiles, customer information and account lifecycle.

### Payment Service
Responsible for payment requests, validation, payment orchestration and payment lifecycle management.

The initial implementation will use a simulated payment provider.

### Rewards Service
Responsible for rewards rules, points accrual, balance calculation and redemption.

### Ledger Service
Responsible for recording financial movements as immutable, auditable ledger entries.

### Notification Service
Responsible for consuming business events and generating customer notifications.

## 3. Communication Patterns

- REST: synchronous service interactions.
- Apache Kafka: asynchronous business event distribution.
- PostgreSQL: persistent storage owned by each service.
- Redis: selected caching and performance use cases.

## 4. Data Ownership

Each microservice owns its persistence model.

Services must not directly read or write another service's database.

For local development, separate databases or schemas may run within a shared PostgreSQL instance. Production deployment can evolve towards independently managed database instances.

## 5. Payment Event Flow

Initial target workflow:

1. A client submits a payment request.
2. Payment Service validates the request.
3. Payment Service calls the simulated payment provider.
4. The payment outcome is persisted.
5. A payment event is published to Kafka.
6. Ledger Service consumes the event and records the financial movement.
7. Rewards Service evaluates the transaction and calculates eligible points.
8. Notification Service consumes relevant events and prepares notifications.

Event publication and database consistency will be addressed through the Transactional Outbox Pattern.

## 6. Observability

The target observability stack includes:

- Prometheus for metrics collection.
- Grafana for dashboards.
- Structured application logs.
- Distributed tracing using OpenTelemetry.

## 7. Deployment Strategy

Development will start locally and progressively introduce:

1. Maven-based Java services.
2. Docker containers.
3. Docker Compose for local dependencies.
4. Kubernetes deployments.
5. AWS deployment architecture.
6. GitHub Actions CI/CD.

## 8. Security and Financial Integrity

The design will progressively introduce:

- Authentication and authorization.
- Input validation.
- Idempotent payment requests.
- Immutable ledger records.
- Secure configuration and secret management.
- Auditability and traceability.

No real cardholder data will be collected or stored.

## 9. Architecture Status

This document describes the initial target architecture.

It is not a claim that all services or infrastructure components have already been implemented.
