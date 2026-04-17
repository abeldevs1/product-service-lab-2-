# CTBE Lab 2 Reflection

**1. Why should the ProductRequest DTO carry the @Valid annotations instead of the Product entity itself?**
Using validation on the DTO enforces strict separation of concerns. It ensures that bad or malicious data is rejected at the Web Layer before it ever reaches the core business logic or the database entity. Furthermore, the validation rules for an incoming API request (e.g., passwords matching) often differ from the constraints stored in the database.

**2. What is the purpose of the Location header returned on a POST 201 Created response, and which HTTP specification mandates it?**
According to HTTP/1.1 semantics (RFC 7231), a 201 Created response should include a `Location` header. It provides the exact URI where the client can retrieve the newly created resource (e.g., `/api/v1/products/1`), preventing the client from having to guess the ID or make a follow-up search query.

**3. Explain the difference between @ControllerAdvice and @ExceptionHandler. When would you use each?**
`@ExceptionHandler` is used to handle specific exceptions thrown within a single controller class. `@ControllerAdvice` is a global interceptor that allows you to consolidate exception handling across *all* controllers in the application. You use `@ControllerAdvice` to enforce a consistent API error format (like RFC 7807 ProblemDetails) everywhere.

**4. In your MockMvc tests you used @Transactional on the test class. What would happen to the database state between tests if you removed this annotation?**
If `@Transactional` is removed, the database state would persist between test executions, leading to "test pollution." For example, if Test A creates a product, Test B might fail because it expects an empty database. `@Transactional` ensures that every test runs in an isolated transaction that automatically rolls back when the test finishes.