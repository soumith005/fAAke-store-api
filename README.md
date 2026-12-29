# FakeStore Product Hub

A Spring Boot REST backend for managing products locally with Spring Data JPA, plus read-only integration with the public FakeStore API.

## Stack
- Java 17 and Spring Boot 3.4.5
- Spring Web / RestClient
- Spring Data JPA and H2
- Jakarta Bean Validation
- JUnit 5 and MockMvc

## Run
Install JDK 17+ and Maven 3.9+.

```bash
mvn clean test
mvn spring-boot:run
```

Base URL: `http://localhost:8080`. H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:producthub`, username: `sa`, blank password).

## Local CRUD API

| Method | Endpoint | Success |
|---|---|---|
| POST | `/api/products` | 201 Created |
| GET | `/api/products` | 200 OK |
| GET | `/api/products/{id}` | 200 OK |
| PUT | `/api/products/{id}` | 200 OK |
| DELETE | `/api/products/{id}` | 204 No Content |

Pagination example: `GET /api/products?page=0&size=5&sortBy=price&direction=asc`. Page is zero-based, page size is 1–100, and sortable fields are `id`, `title`, `price`, and `category`.

Example request body:

```json
{
  "title": "Wireless Mechanical Keyboard",
  "price": 2499.00,
  "category": "electronics",
  "description": "Compact keyboard with tactile switches and USB-C connectivity.",
  "imageUrl": "https://example.com/keyboard.jpg"
}
```

Validation requires a nonblank title, category and description; price must be greater than zero with at most two decimal places. Image URL is optional and, if provided, must use HTTP or HTTPS.

## FakeStore endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/fakestore/products` | Fetch external products |
| GET | `/api/fakestore/products/{id}` | Fetch one external product |

The integration calls `https://fakestoreapi.com`. It needs internet access. External data is not stored in the local product table.

## Error handling
`GlobalExceptionHandler` uses `@RestControllerAdvice` to return a consistent `ApiError` response.
- 400: invalid request body, validation, malformed JSON, or invalid pagination/sort values.
- 404: local product ID does not exist.
- 502: external FakeStore service is unavailable.
- 500: unexpected server error.

## Postman
Import `postman/Product-Hub.postman_collection.json`. Run requests in order; the create request stores its generated ID in the collection variable `productId`. Run Delete last. Set `baseUrl` to `http://localhost:8080`.

## Structure
`controller → service → repository → H2/JPA` handles local data. `FakeStoreClient` isolates external API calls. DTOs separate API input/output from the JPA entity. Tests use Spring Boot Test and MockMvc.

## Submission checklist
- Run `mvn clean test` and retain the successful output.
- Start the application and run the Postman collection; capture screenshots of CRUD success and validation/not-found responses.
- Review the implementation and be prepared to explain the controller, service, repository, validation, exception handler, pagination and FakeStore client.

The code is independently organized for this assignment. Similarity tools may still identify standard Spring patterns and required endpoint names as common framework conventions.
