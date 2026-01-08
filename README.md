# Spring Boot Login & Register API

## Project Description
This is a Backend project using Spring Boot for user registration and login with JWT authentication. The project includes:

- PostgreSQL database for storing user data
- Password hashing using BCryptPasswordEncoder
- JWT token generation for authentication
- Clean separation of layers: Controller / Service / Repository
- Unified error handling using GlobalExceptionHandler
- Input validation for all requests

## Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven
- Postman (for API testing)

## Project Structure
com.example.login_register
│
├── config/
│   ├── SecurityConfig.java
│   └── JwtUtil.java
│
├── user/
│   ├── User.java
│   ├── UserRepository.java
│   ├── UserService.java
│   ├── UserController.java
│   ├── exception/
│   │   └── GlobalExceptionHandler.java
│   └── dto/
│       ├── RegisterRequest.java
│       ├── LoginRequest.java
│       ├── LoginResponse.java
│       ├── UserResponse.java
│       └── ErrorResponse.java

## How to Run

1. **Create the PostgreSQL database**:
1. **Configure application.yml**:
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/system_app_db
    username: your_db_username
    password: your_db_password
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true

## Test API endpoints using Postman
POST /api/users/register

POST /api/users/login

GET /api/users (requires JWT token)

**Using JWT**

Include the token generated after login in the Authorization header for protected endpoints:
Authorization: Bearer <your_token_here>
