# Sprint Tracker

A Spring Boot application for tracking sprint stories and managing backlog data.

## Overview

This application provides a simple REST API for creating, reading, updating, and deleting sprint stories. It includes a service layer for business logic, a controller layer for HTTP endpoints, and utility support for Excel-based import/export.

## Features

- CRUD operations for sprint stories
- REST API endpoints managed by `StoryController`
- Business logic contained in `StoryService`
- Domain model under `model/` with `Story`
- Excel utility support via `ExcelUtil`
- Centralized configuration in `application.properties`

## Prerequisites

- Java 17 or higher
- Maven 3.8+

## Build

```bash
mvn clean package
```

## Run

```bash
mvn spring-boot:run
```

Or run the packaged JAR:

```bash
java -jar target/sprinttracker-0.0.1-SNAPSHOT.jar
```

## Project Structure

- `src/main/java/com/sprinttracker/`
  - `SprintTrackerApplication.java` — application entry point
  - `controller/` — REST controllers
  - `service/` — business logic services
  - `model/` — domain model classes
  - `util/` — helper utilities such as Excel exports/imports
  - `exception/` — exception handling classes
  - `config/` — application configuration
- `src/main/resources/application.properties` — Spring Boot configuration

## API Endpoints

Common REST endpoints are expected to include:

- `GET /stories`
- `GET /stories/{id}`
- `POST /stories`
- `PUT /stories/{id}`
- `DELETE /stories/{id}`

> Confirm endpoint paths by reviewing `StoryController.java`.

## Configuration

Update `src/main/resources/application.properties` to customize the server port, database connections, logging, or other application settings.

## Development

1. Clone the repository
2. Open the project in your IDE
3. Build with Maven
4. Run and test endpoints with Postman, curl, or another REST client

## License

Add your preferred license information here.
