# Architecture

## Flow

1. Client sends notification request
2. REST API validates payload
3. Producer publishes event to Kafka
4. Consumer processes notification
5. Redis checks duplicate event
6. Email service sends email
7. PostgreSQL stores notification status

---

## Components

### Notification API
Accepts notification requests.

### Kafka
Handles asynchronous communication.

### Redis
Prevents duplicate notification processing.

### PostgreSQL
Stores notification history and status.

### Mailtrap
Used for email testing.

---

## High-Level Design

Client
↓
Spring Boot API
↓
Kafka Producer
↓
Kafka Topic
↓
Kafka Consumer
↓
Redis Idempotency
↓
Email Service
↓
PostgreSQL