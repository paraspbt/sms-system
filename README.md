# Polyglot Distributed SMS Service

This project implements a distributed SMS system using two microservices:
- **SMS Sender** (Java, Spring Boot)
- **SMS Store** (Go, net/http)

The system demonstrates inter-service communication using Kafka, Redis-based blocking logic, and MongoDB persistence.

---

## Architecture Overview

Client
-> Java SMS Sender (Spring Boot)
-> Redis (blocked user check)
-> Mock SMS Vendor
-> Kafka (sms-events topic)
-> Go SMS Store
-> MongoDB

---

## Services

### 1. SMS Sender (Java / Spring Boot - Port 8080)

**Responsibilities**
- Exposes REST API to send SMS
- Validates input
- Checks blocked users from Redis
- Mocks 3rd-party SMS vendor
- Publishes SMS events to Kafka

| API          |  Method       | Endpoint |
| :-           | :-            | :-       |
| **Send SMS** | `POST`        | `/v1/sms/send`|

**Request Body:**
```json
{
  "phoneNumber": "7310633088",
  "message": "Your order has been shipped!"
}
```

**Response:**
```json
{
  "status": "SUCCESS",
  "message": "SMS request processed successfully"
}
```

---

### 2. SMS Store (Go - Port 8081)
**Responsibilities**
- Exposes API to fetch user SMS history
- Consumes Kafka events
- Persists SMS records to MongoDB

| API          |  Method       | Endpoint |
| :-           | :-            | :-       |
| **Get messages** | `GET`        | `/v1/user/{phone_number}/messages`|

---

## Running the System

### 1. Start Infrastructure

```bash
docker compose up -d
```


### 2. Start Go SMS Store

```bash
cd sms-store
go run main.go
```
Runs on port 8080



### 2. Start Java SMS Sender

```bash
cd sms-sender
./mvnw spring-boot:run
```
Runs on port 8081


## Demo Flow

### 1. Block a user (Optionally)
```bash
docker exec -it redis redis-cli
SET blocked_user:9876543210 true
```

### 2. Send SMS
```bash
curl -X POST http://localhost:8080/v1/sms/send \
  -H "Content-Type: application/json" \
  -d '{
    "phoneNumber": "7310633088",
    "message": "Hello"
  }'
```

### 3. Get Messages

```bash
curl -X GET http://localhost:8081/v1/user/7310633088/messages
```


### 4. Unblock (Optional)

```bash
DEL blocked_user:7310633088
```

---