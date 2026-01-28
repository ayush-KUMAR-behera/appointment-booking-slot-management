# Appointment Booking & Time Slot Management (Spring Boot + MySQL)

A production-ready Appointment Booking & Time Slot Management System built with Spring Boot. 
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

## Key Features

Complete CRUD operations for appointments and time slots
Advanced entity relationships (@OneToOne, @OneToMany, @ManyToOne)
RESTful API with Swagger documentation
Bean validation and transaction management
Global exception handling with custom errors
DTO pattern for clean architecture
---

## Core Concepts

JPA & Hibernate
Entity relationships with LAZY fetching
Cascade types and orphan removal
Enum mapping for status management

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

## Database Configuration
application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/Projects
spring.datasource.username=root
spring.datasource.password=TIGER
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

---

## API documentation available at Swagger UI

Key Functionalities
Appointment Management: CRUD operations with status tracking (SCHEDULED, COMPLETED, CANCELLED)
Time Slot Management: Dynamic availability tracking with auto-status updates
Validation: Conflict prevention and business rule enforcement
Exception Handling: Consistent error responses with detailed messages

Access Points
Application: http://localhost:8080
Swagger UI: http://localhost:8080/swagger-ui.html

---

## API Endpoints

Method          Endpoint                   Description 

POST            /api/appointments          Create appointment
GET             /api/appointments/{id}     Get appointment
GET             /api/appointments          List appointments
PUT             /api/appointments/{id}     Update appointment
DELETE          /api/appointments/{id}     Cancel appointment
GET             /api/timeslots/available   Get available slots
POST           /api/timeslots              Create time slot

---

## Future Enhancements

Spring Security authentication
Email notifications
Docker containerization

---

## Author
Ayush Kumar Behera


