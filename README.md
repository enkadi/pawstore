# PawStore 🐾

A RESTful backend API for an online pet store built with Java 21 and Spring Boot 4. Supports product and pet catalogue browsing, user authentication with JWT, shopping cart management, and transactional checkout with stock management.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4 |
| ORM | Spring Data JPA / Hibernate |
| Database | PostgreSQL 18 |
| Migrations | Flyway |
| Connection pool | HikariCP |
| Auth | Spring Security + JWT (JJWT) |
| Build tool | Maven |

---

## Features

- **Catalogue** — browse products and pets by category
- **Authentication** — register and login with JWT token-based auth
- **Cart** — add, view, and remove items with real-time subtotal calculation
- **Checkout** — atomic transactional checkout with stock validation and auto-decrement
- **Order history** — view past orders per user
- **Exception handling** — consistent JSON error responses across all endpoints

---

## Project Structure

```
src/main/java/com/pawstore/
├── controller/      # HTTP layer — request/response only
├── service/         # Business logic and transaction management
├── repository/      # Database access via Spring Data JPA
├── entity/          # JPA entities mapping to PostgreSQL tables
├── dto/             # Request and response shapes for the API
├── exception/       # Custom exceptions and global handler
└── config/          # Security, JWT, and OpenAPI configuration

src/main/resources/
└── db/migration/    # Flyway versioned SQL migrations (V1–V7)
```

---

## Database Schema

```
users
  id, email, name, password, created_at

categories
  id, name

products
  id, category_id → categories, name, description, price, stock_quantity, created_at

pets
  id, category_id → categories, name, description, price, breed, birth_date, status, created_at

carts
  id, user_id → users, created_at

cart_items
  id, cart_id → carts, product_id → products, quantity, created_at

orders
  id, user_id → users, total, status, created_at

order_items
  id, order_id → orders, product_id → products, quantity, unit_price, created_at
```

---

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL 18
- Maven 3.9+

### 1. Clone the repository

```bash
git clone https://github.com/yourusername/pawstore.git
cd pawstore
```

### 2. Create the database

```sql
CREATE DATABASE pawstore;
```

### 3. Configure environment

Create `src/main/resources/application.properties` using the example below.
Never commit credentials to Git.

```properties
spring.application.name=pawstore
server.port=8081

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/pawstore
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

# HikariCP
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=10
spring.datasource.hikari.connection-timeout=30000
spring.datasource.hikari.max-lifetime=1800000

# JPA
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true

# Flyway
spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration

# JWT
jwt.secret=your-secret-key-min-32-chars
jwt.expiration=86400000
```

### 4. Run the application

```bash
mvn spring-boot:run
```

Flyway runs all migrations automatically on startup. The app is ready at `http://localhost:8081`.

---

## API Reference

All protected endpoints require:
```
Authorization: Bearer <token>
```

---

### Auth

#### Register
```
POST /api/auth/register
```
Request:
```json
{
  "name": "Ama Owusu",
  "email": "ama@example.com",
  "password": "secret123"
}
```
Response `201`:
```json
{
  "token": "eyJhbGci...",
  "name": "Ama Owusu",
  "email": "ama@example.com"
}
```

#### Login
```
POST /api/auth/login
```
Request:
```json
{
  "email": "ama@example.com",
  "password": "secret123"
}
```
Response `200`:
```json
{
  "token": "eyJhbGci...",
  "name": "Ama Owusu",
  "email": "ama@example.com"
}
```

---

### Categories

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| GET | `/api/categories` | No | List all categories |
| GET | `/api/categories/{id}` | No | Get category by id |

---

### Products

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| GET | `/api/products` | No | List all products |
| GET | `/api/products/{id}` | No | Get product by id |
| GET | `/api/products/category/{categoryId}` | No | Products by category |

Response shape:
```json
{
  "id": 1,
  "categoryName": "Pet Food",
  "name": "Premium Dog Food 5kg",
  "description": "High protein dry food for adult dogs",
  "price": 45.99,
  "stockQuantity": 98
}
```

---

### Pets

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| GET | `/api/pets` | No | List all pets |
| GET | `/api/pets/{id}` | No | Get pet by id |
| GET | `/api/pets/category/{categoryId}` | No | Pets by category |

Response shape:
```json
{
  "categoryName": "Dogs",
  "name": "Golden Retriever",
  "description": "Friendly and loyal family dog",
  "breed": "Golden Retriever",
  "ageMonths": 8,
  "status": "AVAILABLE",
  "price": 850.00
}
```

---

### Cart 🔒

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| GET | `/api/cart` | Yes | View cart |
| POST | `/api/cart/items` | Yes | Add item to cart |
| DELETE | `/api/cart/items/{cartItemId}` | Yes | Remove item from cart |

Add item request:
```json
{
  "productId": 1,
  "quantity": 2
}
```

Cart response:
```json
{
  "cartId": 1,
  "items": [
    {
      "cartItemId": 1,
      "productName": "Premium Dog Food 5kg",
      "quantity": 2,
      "unitPrice": 45.99,
      "subtotal": 91.98
    }
  ],
  "total": 91.98
}
```

---

### Orders 🔒

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| POST | `/api/orders/checkout` | Yes | Checkout cart → create order |
| GET | `/api/orders` | Yes | View order history |
| GET | `/api/orders/{id}` | Yes | View single order |

Checkout response `201`:
```json
{
  "orderId": 1,
  "status": "PENDING",
  "items": [
    {
      "productName": "Premium Dog Food 5kg",
      "quantity": 2,
      "unitPrice": 45.99,
      "subtotal": 91.98
    }
  ],
  "total": 91.98,
  "createdAt": "2026-05-16T03:04:02"
}
```

---

## Error Responses

All errors return a consistent JSON shape:

```json
{
  "timestamp": "2026-05-16T03:04:02",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 999"
}
```

| Status | Meaning |
|---|---|
| 400 | Bad request — invalid input |
| 401 | Unauthorized — missing or invalid token |
| 403 | Forbidden — valid token but insufficient access |
| 404 | Resource not found |
| 409 | Conflict — e.g. email already registered |
| 500 | Internal server error |

---

## Design Decisions

**Schema first** — the database schema was designed and versioned with Flyway before any Java code was written. Flyway owns all schema changes; Hibernate is set to `validate` only.

**Layered architecture** — strict separation between controller (HTTP), service (business logic), and repository (data access). No business logic in controllers, no direct repository calls from controllers.

**DTOs over entities** — API responses use dedicated DTO classes. JPA entities are never returned directly from controllers, preventing accidental exposure of internal fields.

**Transactional checkout** — the checkout flow uses `@Transactional(isolation = Isolation.SERIALIZABLE)` to prevent race conditions where two concurrent users could both purchase the last unit of stock.

**JWT stateless auth** — no server-side sessions. Every request carries a self-contained JWT token. `SessionCreationPolicy.STATELESS` is enforced in Spring Security.

**BCrypt password hashing** — passwords are never stored in plain text. BCrypt with default strength (10 rounds) is used for all password encoding.

---

## Author

Emmanuel — Java backend developer
