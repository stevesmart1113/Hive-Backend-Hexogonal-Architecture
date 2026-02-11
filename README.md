# Indego Backend

A reactive backend service built with Spring Boot for user management and authentication, following hexagonal architecture principles.

## Overview

Indego Backend provides RESTful APIs for user authentication and management. It uses reactive programming with Spring WebFlux, R2DBC for database interactions, and JWT for secure authentication.

## Features

- **User Authentication**: Login with email and password, JWT token generation
- **User Management**: Create, read, update, delete users
- **Pagination**: Support for paginated user listings
- **Reactive Architecture**: Built with Spring WebFlux for non-blocking operations
- **Security**: JWT-based authentication with Spring Security

## Technology Stack

- **Framework**: Spring Boot 4.0.2
- **Language**: Java 17
- **Reactive Web**: Spring WebFlux
- **Database**: PostgreSQL with R2DBC
- **Migration**: Flyway
- **Authentication**: JWT (JSON Web Tokens)
- **Build Tool**: Gradle
- **Architecture**: Hexagonal Architecture

## Project Structure

```
src/main/java/com/gh/indegobackend/
├── adapter/
│   ├── inbound/          # REST controllers
│   └── outbound/         # Persistence adapters
├── application/
│   └── usecase/          # Business logic
├── config/               # Configuration classes
├── domain/               # Domain models and repositories
└── IndegoBackendApplication.java
```

## API Endpoints

### Authentication
- `POST /login` - User login
  - Request: `{"email": "string", "password": "string"}`
  - Response: `{"token": "jwt_token"}` or `{"error": "Invalid email or password"}`

### User Management
- `GET /users` - Get all users (paginated)
  - Query params: `page` (default 0), `size` (default 10)
- `POST /users` - Create a new user
  - Request: `{"email": "string", "password": "string"}`
- `GET /users/{id}` - Get user by ID
- `DELETE /users/{id}` - Delete user by ID

## Prerequisites

- Java 17
- PostgreSQL database
- Gradle (or use included wrapper)

## Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd indego-backend
   ```

2. **Database Setup**
   - Create a PostgreSQL database named `indego` on port 5431
   - Update database credentials in `src/main/resources/application.properties` if needed

3. **Run Database Migrations**
   - Uncomment Flyway configuration in `application.properties`
   - Or run the migration manually:
     ```sql
     CREATE TABLE users (
         id BIGSERIAL PRIMARY KEY,
         email VARCHAR(255) NOT NULL UNIQUE,
         password VARCHAR(255) NOT NULL,
         created_at TIMESTAMP NOT NULL DEFAULT NOW(),
         updated_at TIMESTAMP NOT NULL DEFAULT NOW(),
         status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE'
     );
     ```

4. **Build and Run**
   ```bash
   ./gradlew build
   ./gradlew bootRun
   ```

The application will start on `http://localhost:8080`

## Configuration

Key configuration properties in `application.properties`:

- **Database**: `spring.r2dbc.url`, `spring.r2dbc.username`, `spring.r2dbc.password`
- **JWT**:
  - `jwt.secret`: Hex-encoded 256-bit (64-character) secret key for HS256 signing
  - `jwt.expiration`: Token expiration time in milliseconds (default: 86400000 = 1 day)
- **Logging**: `logging.level.com.gh.indegobackend`

**Note**: The JWT secret must be a valid hex string representing at least 256 bits. Changing the secret will invalidate all existing tokens.

## Architecture

This project follows **Hexagonal Architecture** (Ports and Adapters):

- **Domain Layer**: Core business logic and entities
- **Application Layer**: Use cases that orchestrate domain operations
- **Adapter Layer**:
  - **Inbound Adapters**: REST controllers handling HTTP requests
  - **Outbound Adapters**: Database repositories and external service integrations

## Security

- Passwords are hashed using Spring Security's `PasswordEncoder`
- JWT tokens are used for stateless authentication
- Reactive security configuration with custom JWT filter

## Development

- **DevTools**: Enabled for hot reloading during development
- **Logging**: Debug level logging for the application package
- **Testing**: JUnit 5 with Spring Boot test starters

## Contributing

1. Follow the hexagonal architecture principles
2. Write reactive code using Reactor
3. Add appropriate tests for new features
4. Update documentation as needed

## License

[Add license information here]# Hive-Backend-Hexogonal-Architecture
