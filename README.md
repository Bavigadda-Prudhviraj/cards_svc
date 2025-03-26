# Cards Microservice

## Overview
The **Cards Microservice** is a Spring Boot-based service that manages customer card details, including card issuance, status updates, and transaction tracking.

## Features
- Create, retrieve, update, and delete card details
- Validate mobile number and card details
- Maintain billing cycle and payment due dates
- Handle card statuses: ACTIVE, BLOCKED, EXPIRED

## Tech Stack
- **Java 21**
- **Spring Boot** (Spring Data JPA, Spring Validation, Spring Security)
- **MySQL** as the database
- **Lombok** for reducing boilerplate code
- **Flyway** for database migrations
- **Swagger (Springdoc OpenAPI)** for API documentation
- **SonarQube** for code quality analysis
- **Docker** for containerization

## Project Structure
```
cards-microservice/
│-- src/
│   ├── main/
│   │   ├── java/org/prudhviraj/cards_svc/
│   │   │   ├── controller/    # REST Controllers
│   │   │   ├── service/       # Business Logic
│   │   │   ├── repository/    # JPA Repository
│   │   │   ├── entity/        # Database Entities
│   │   │   ├── dto/           # Data Transfer Objects
│   │   │   ├── mapper/        # DTO-Entity Mappers
│   │   ├── resources/
│   │       ├── application.yml # Configuration file
│   │       ├── db/migration/   # Flyway scripts
│-- Dockerfile
│-- README.md
│-- pom.xml
```

## API Endpoints
| HTTP Method | Endpoint                 | Description           |
|------------|-------------------------|-----------------------|
| POST       | `/api/v1/cards/create`  | Create a new card     |
| GET        | `/api/v1/cards/{id}`    | Get card details by ID |
| PUT        | `/api/v1/cards/update`  | Update card details   |
| DELETE     | `/api/v1/cards/{id}`    | Delete a card        |

## Running the Application
### Prerequisites
- Java 21
- MySQL
- Maven
- Docker (Optional)

### Steps to Run
```sh
git clone <repository-url>
cd cards-microservice
mvn clean install
mvn spring-boot:run
```

### Running with Docker
```sh
docker build -t cards-microservice .
docker run -p 9000:9000 --name cards-microservice cards-microservice
```

## Environment Configuration (application.yml)
```yaml
server:
  port: 9000

spring:
  application:
    name: cards-service
  datasource:
    url: jdbc:mysql://localhost:3306/cards_db
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
  flyway:
    enabled: true
```

## License
This project is licensed under the MIT License.

---
🚀 **Developed by Bavigadda Prudhviraj**

