# JavaSpringBootHelloWorld

A basic Spring Boot HelloWorld web application demonstrating REST endpoints.

## Description

This is a simple Spring Boot application that provides several REST endpoints to demonstrate basic web functionality.

## Prerequisites

- Java 17 or higher
- Maven 3.6+ 

## Getting Started

### Building the application
```bash
mvn clean compile
```

### Running the application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Running tests
```bash
mvn test
```

## Available Endpoints

- `GET /` - Returns a basic hello world message
- `GET /hello?name={name}` - Returns a personalized greeting (defaults to "World")
- `GET /greetings` - Returns a greeting message from the application

## Example Usage

```bash
# Basic hello world
curl http://localhost:8080/

# Personalized greeting
curl http://localhost:8080/hello?name=Spring

# Greetings endpoint
curl http://localhost:8080/greetings
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/helloworld/
│   │   ├── HelloWorldApplication.java
│   │   └── HelloWorldController.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/example/helloworld/
        ├── HelloWorldApplicationTests.java
        └── HelloWorldControllerTests.java
```

## Technology Stack

- Spring Boot 3.2.0
- Java 17
- Maven
- JUnit 5
