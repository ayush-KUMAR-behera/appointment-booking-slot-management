# Appointment Booking & Time Slot Management (Spring Boot + MySQL)

This project demonstrates complete usage of **Spring Boot, JPA, and Hibernate**
to build a real-world **Appointment Booking & Time Slot Management system**.  
It focuses on entity relationships, transactional service logic, validation,
exception handling, and Swagger-based API documentation using MySQL.

---

## Tech Stack

| Layer             | Technology                  |
| ----------------- | --------------------------- |
| Language          | Java 17                     |
| Framework         | Spring Boot 3               |
| ORM               | JPA / Hibernate             |
| Database          | MySQL                       |
| API Documentation | Swagger (Springdoc OpenAPI) |
| Mapping           | ModelMapper                 |
| Build Tool        | Maven                       |


---

## Concepts Implemented

 JPA & Hibernate

@OneToOne

@OneToMany

@ManyToOne

Fetch Types (LAZY)

Cascade Types

Orphan Removal

Enum mapping

Spring Boot & Backend Design

RESTful API design

DTO-based request & response handling

ModelMapper (Entity ↔ DTO)

Transaction Management (@Transactional)

Bean Validation (@Valid, @NotNull, @Future, etc.)

Global Exception Handling (@ControllerAdvice)

Custom Business Exceptions

Clean Service & Repository layers

---

## Project Structure

src/main/java
 ┣ controller        → REST Controllers
 ┣ service
 ┃ ┗ impl            → Business Logic Implementation
 ┣ repository        → JPA Repositories
 ┣ dto               → Request & Response DTOs
 ┣ entity
 ┃ ┗ enums            → Domain Enums
 ┣ exception          → Custom Exceptions & Global Handler
 ┣ config             → Configuration Classes
 ┗ AppointmentBookingAndSlotManagementApplication


---

## API Documentation (Swagger)

Swagger UI is available after running the application:

http://localhost:8080/swagger-ui/index.html

Features:

Interactive API testing

Request/response schema visibility

Validation error previews

## Database Configuration

`application.properties`:

```propertie
spring.datasource.url=jdbc:mysql://localhost:3306/Projects
spring.datasource.username=root
spring.datasource.password=TIGER

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
