# Lab Report: Product Catalogue API (Lab 2)

**Course:** CTBE - Advanced Spring Boot Development  
**Student Name:** Abel  
**Date:** April 25, 2026  
**Repository:** [product-service-lab-2-](https://github.com/abeldevs1/product-service-lab-2-)

---

## 1. Introduction
The objective of this lab was to implement a RESTful web service for a Product Catalogue using Spring Boot 3. The project focuses on core backend development principles, including layered architecture, Data Transfer Objects (DTOs), robust validation, and standard-compliant error handling.

## 2. Technical Stack
- **Language:** Java 21
- **Framework:** Spring Boot 3.3.0
- **Build Tool:** Maven
- **Database:** H2 (In-memory) for development and testing
- **Libraries:** Spring Data JPA, Jakarta Validation, Jackson

## 3. Implementation Details

### 3.1 Layered Architecture
The application follows a clean, layered architecture to maintain separation of concerns:
- **Controller Layer:** `ProductController` handles HTTP requests and defines the API contract.
- **Service Layer:** `ProductService` contains the business logic and orchestrates data flow between the controller and repository.
- **Repository Layer:** `ProductRepository` (extending `JpaRepository`) manages database interactions.
- **Model/Entity Layer:** `Product` entity represents the database schema.

### 3.2 Data Transfer Objects (DTO)
To decouple the API contract from the internal database schema, two distinct DTOs were used:
- **`ProductRequest`**: Used for capturing input data during Create (POST) and Update (PUT) operations. It includes `@Valid` annotations to enforce data integrity (e.g., non-empty names, positive prices).
- **`ProductResponse`**: Used for returning data to the client, ensuring only necessary fields are exposed.

### 3.3 Exception Handling
The API implements **RFC 7807 Problem Details** for consistent error reporting. A global exception handler (`@ControllerAdvice`) catches custom exceptions like `ResourceNotFoundException` and returns a standard JSON error structure with appropriate HTTP status codes (e.g., 404 for missing items).

### 3.4 API Endpoints
| Method | Endpoint | Description | Implementation Highlight |
|--------|----------|-------------|--------------------------|
| GET | `/api/v1/products` | List all products | Uses Stream API for DTO mapping |
| GET | `/api/v1/products/{id}` | Get single product | Throws 404 if not found |
| POST | `/api/v1/products` | Create product | Returns `201 Created` with `Location` header |
| PUT | `/api/v1/products/{id}` | Update product | Full replacement update |
| DELETE | `/api/v1/products/{id}` | Remove product | Returns `204 No Content` |

---

## 4. Testing and Verification

### 4.1 Automated Testing
The project includes a comprehensive test suite using **JUnit 5**, **Mockito**, and **MockMvc**.
- **Unit Tests:** Validated service logic in isolation.
- **Integration Tests:** `ProductControllerTest` performs web-layer testing by mocking the service layer. It verifies status codes, JSON response structure, and validation logic.

**Verification Result:**  
All 8 tests in `ProductControllerTest` passed successfully.
```bash
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### 4.2 Manual Verification
A Postman collection (`postman/product-service-lab2.json`) was used to verify the API end-to-end. Swagger UI was also enabled at `/swagger-ui.html` for interactive documentation and testing.

---

## 5. Reflection

**1. Why should the ProductRequest DTO carry the @Valid annotations instead of the Product entity itself?**  
Validating at the DTO level enforces separation of concerns, rejecting invalid data at the boundary before it reaches business logic. It also allows different validation rules for requests vs. persistence.

**2. What is the purpose of the Location header returned on a POST 201 Created response?**  
In compliance with RFC 7231, the `Location` header provides the URI of the newly created resource, allowing clients to access it immediately without a separate search.

**3. Explain the difference between @ControllerAdvice and @ExceptionHandler.**  
`@ExceptionHandler` is local to a specific controller, while `@ControllerAdvice` provides a global interceptor for consistent exception handling across the entire application.

**4. What would happen if @Transactional was removed from the test class?**  
The database state would persist between tests, leading to "test pollution," where one test's data affects subsequent tests. `@Transactional` ensures automatic rollback after each test.

---

## 6. Conclusion
The implementation successfully meets all requirements for Lab 2. The use of Spring Boot best practices ensures that the Product Catalogue API is scalable, maintainable, and easy to consume via standard HTTP clients.
