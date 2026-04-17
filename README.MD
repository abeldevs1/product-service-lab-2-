# Product Catalogue API (Lab 2)

![Build Status](https://github.com/YOUR_GITHUB_USERNAME/productservice/actions/workflows/ci.yml/badge.svg)

## Overview
A RESTful API for managing a product catalogue using Spring Boot 3, Spring Data JPA, and H2. This lab demonstrates layered architecture, DTO patterns, and RFC 7807 Problem Details.

## Tech Stack
- **Java 21**
- **Spring Boot 3.3.0**
- **H2 Database** (In-memory)
- **Maven**

## API Endpoints
| Method | Endpoint | Description | Status Code |
|--------|----------|-------------|-------------|
| GET | `/api/v1/products` | List all products | 200 OK |
| GET | `/api/v1/products/{id}` | Get single product | 200 OK / 404 |
| POST | `/api/v1/products` | Create product | 201 Created |
| PUT | `/api/v1/products/{id}` | Update product | 200 OK / 404 |
| DELETE | `/api/v1/products/{id}` | Remove product | 204 No Content |

## How to Run
1. Clone the repo.
2. Run `mvn spring-boot:run`.
3. Access Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Testing
Run the automated test suite:
```bash
mvn test