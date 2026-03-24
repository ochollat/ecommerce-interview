# E-Commerce API

A REST API built with Spring Boot, PostgreSQL, and JWT authentication.

## Requirements

- Java 21
- Docker (for PostgreSQL)

## Setup

```bash
cp .env.sample .env
```

Update `.env` if needed, then start the database:

```bash
docker-compose up -d
```

Run the app:

```bash
./gradlew bootRun
```

Flyway will handle the schema and seed data automatically on first run.

## Endpoints

### Auth

```
POST /auth/register
POST /auth/login
```

### Products

```
GET /products?page=0&size=10&category=&name=&minPrice=&maxPrice=
```

### Cart (requires auth)

```
GET    /cart
POST   /cart/items
PATCH  /cart/items/{id}
DELETE /cart/items/{id}
DELETE /cart
```

### Orders (requires auth)

```
POST /orders/checkout
GET  /orders?page=0&size=10
GET  /orders/{id}
```

## Auth

Pass the JWT token from `/auth/login` as a Bearer token on protected endpoints:

```
Authorization: Bearer <token>
```

## Notes

- Cart prices always reflect current product prices
- Checkout is transactional — stock is deducted and cart is cleared atomically
- Duplicate checkout requests within 10 seconds return the same order