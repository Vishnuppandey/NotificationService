# Notification Delivery Platform

Production-style event-driven notification system built using Spring Boot, Kafka, PostgreSQL, Redis, and Docker.

## Features

- Asynchronous notification processing
- Kafka producer-consumer architecture
- Email delivery integration using Mailtrap
- Retry mechanism for failed notifications
- Redis-based idempotency
- PostgreSQL persistence
- Dockerized deployment
- Environment-based configuration

---

## Tech Stack

- Java 17
- Spring Boot
- Apache Kafka
- PostgreSQL
- Redis
- Docker & Docker Compose
- Spring Data JPA
- Mailtrap

---

## Architecture

Client → REST API → Kafka Producer → Kafka Topic → Kafka Consumer → Redis Idempotency Check → Email Service → PostgreSQL

---

## API Endpoint

### Create Notification

POST `/api/notifications`

### Request Body

```json
{
  "recipient": "test@gmail.com",
  "subject": "Kafka Test",
  "message": "Hello",
  "channel": "EMAIL"
}
```

---

## Run Locally

```bash
mvn clean package
docker compose up --build
```

---

## Future Improvements

- Circuit Breaker
- Rate Limiting
- Observability with Prometheus/Grafana
- Kubernetes Deployment
- Dead Letter Queue
- Notification Templates
- Multi-channel notifications (SMS, Push)
