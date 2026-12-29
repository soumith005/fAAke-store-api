# FakeStore Product API

A Spring Boot REST API demonstrating product management with Spring Data JPA, validation, pagination, centralized exception handling, and integration with the public FakeStore API.

## Features
- Product CRUD endpoints
- Bean Validation with `@Valid`
- Centralized error responses via `@RestControllerAdvice`
- Pagination and sorting through Spring Data JPA
- FakeStore API proxy endpoints
- H2 database for local development
- Postman collection and integration tests

## Run locally
Requirements: Java 17+ and Maven 3.8+.

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Product endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/products | Create product |
| GET | /api/products | List products (paged) |
| GET | /api/products/{id} | Get product |
| PUT | /api/products/{id} | Update product |
| DELETE | /api/products/{id} | Delete product |
| GET | /api/fakestore/products | Fetch FakeStore products |
| GET | /api/fakestore/products/{id} | Fetch one FakeStore product |

Example pagination: `GET /api/products?page=0&size=5&sortBy=price&direction=asc`.

## Testing
Import `postman/Product-Hub.postman_collection.json` into Postman. Run automated tests with:

```bash
mvn test
```

## Project structure
```
src/main/java/com/soumith/producthub/
  client/       FakeStore HTTP client
  config/       External API configuration
  controller/   REST controllers
  dto/          Request and response models
  entity/       JPA entity
  exception/    Custom exceptions and global handler
  repository/   Spring Data repository
  service/      Business logic
src/test/       Integration tests
postman/        Postman collection
```

This repository is an independently structured learning implementation. Review the code, run the tests, and understand each endpoint before submitting coursework.
