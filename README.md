# Appointment Booking & Time Slot Management (Spring Boot + MySQL)

This project demonstrates complete usage of **Spring Boot, JPA, and Hibernate**
to build a real-world **Appointment Booking & Time Slot Management system**.  
It focuses on entity relationships, transactional service logic, validation,
exception handling, and Swagger-based API documentation using MySQL.

---

## Tech Stack

- Java 17  
- Spring Boot 3  
- JPA / Hibernate  
- MySQL  
- Swagger (Springdoc OpenAPI)  
- ModelMapper  
- Maven  

---

## Concepts Implemented

- Entity Mapping  
  - @OneToOne  
  - @OneToMany  
  - @ManyToOne  
- Fetch Types (LAZY)  
- Cascade Types & Orphan Removal  
- DTO-Based API Design  
- ModelMapper (Entity ↔ DTO mapping)  
- Transaction Management (`@Transactional`)  
- Bean Validation (`@Valid`)  
- Global Exception Handling (`@ControllerAdvice`)  
- Custom Exceptions  
- Swagger / OpenAPI Documentation  

---

## Project Structure

src/main/java  
 ┣ controller  
 ┣ service  
 ┃ ┗ impl  
 ┣ repository  
 ┣ dto  
 ┣ entity  
 ┃ ┗ enums  
 ┣ exception  
 ┣ config  
 ┗ AppointmentBookingAndSlotManagementApplication  

---

## API Documentation (Swagger)

Swagger UI is available after running the application:

http://localhost:8080/swagger-ui/index.html