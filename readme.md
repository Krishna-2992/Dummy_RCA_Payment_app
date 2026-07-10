# Dummy RCA Payment App

This is a small Spring Boot Java application intended as a target for root-cause-analysis exercises. It exposes simple payment endpoints and a couple of endpoints that intentionally produce errors/slowdowns so an RCA utility can analyze logs and traces.

Quick run

Prerequisites: Java 17+, Maven

Run with:

```bash
mvn spring-boot:run
```

Endpoints

- POST /api/payments — create a payment (JSON body: `{"amount": 12.34, "currency": "USD"}`)
- GET /api/payments — list payments
- GET /api/payments/{id} — get a payment
- GET /api/incidents/nullpointer — triggers a NullPointerException (for RCA)
- GET /api/incidents/timeout — simulates a long-running operation (~5s) (for RCA)

Logs and analysis

The application logs key events (payment.created) and will print stack traces for unhandled exceptions. Use these logs and endpoints to create incidents for your RCA tooling.

Project files of interest

- `pom.xml` — Maven config
- `src/main/java/com/example/dummyrca` — application sources
- `src/main/resources/logback-spring.xml` — logging
a dummy repository for the RCA Agent Github MCP testing