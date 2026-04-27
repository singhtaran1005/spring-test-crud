# Restrausearch

A Spring Boot backend application for restaurant search.

## Description

This is a backend service built with Spring Boot to handle restaurant search functionalities. It provides RESTful APIs for user management and other related features.

## Technologies Used

- **Java**: 17
- **Spring Boot**: 3.5.0
- **Maven**: For dependency management
- **H2 Database**: In-memory database for development
- **Lombok**: For reducing boilerplate code
- **SpringDoc OpenAPI**: For API documentation

## Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use the included Maven wrapper)

## How to Run Locally

1. **Clone the repository** (if not already done):
   ```
   git clone <repository-url>
   cd restrausearch
   ```

2. **Build the project**:
   ```
   ./mvnw clean install
   ```

3. **Run the application**:
   ```
   ./mvnw spring-boot:run
   ```

4. **Access the application**:
   - The application will start on `http://localhost:8080`
   - API documentation (Swagger UI) can be accessed at `http://localhost:8080/swagger-ui.html`

## API Endpoints

- User-related endpoints are handled by `UserController`
- Health checks via Spring Boot Actuator

## Development

- Use your favorite IDE (e.g., IntelliJ IDEA, Eclipse) to open the project.
- The application uses H2 in-memory database, so no external database setup is required for development.

## Testing

Run tests with:
```
./mvnw test
```

## Contributing

Please follow standard contribution guidelines.

## License

[Add license information if applicable]
