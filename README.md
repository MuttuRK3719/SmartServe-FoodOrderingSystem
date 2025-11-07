# 🍽️ Online Food Ordering System – Spring Boot

A scalable backend for online food ordering with layered architecture using **Spring Boot** and **MySQL**.

## Features
- Restaurant listing
- Order placement
- JWT authentication
- Payment simulation
- DTO-ready services & repositories
- JUnit + Postman validation

## Tech
Spring Boot, Spring Security (JWT), Spring Data JPA, MySQL, JUnit, Lombok

## Run locally
1. Create DB:
   ```sql
   CREATE DATABASE fooddb;
   ```
2. Update `src/main/resources/application.properties` if needed.
3. Build & run:
   ```bash
   ./mvnw spring-boot:run
   ```
   or with Maven installed:
   ```bash
   mvn spring-boot:run
   ```

### Sample flow
1. Login (no auth required):
   - POST `/api/auth/login` with body:
     ```json
     {"email":"user@example.com","password":"password"}
     ```
   - Copy `"token"` from response.
2. Get restaurants:
   - GET `/api/restaurants` with `Authorization: Bearer <token>`
3. Place order:
   - POST `/api/order` body:
     ```json
     {"userId":1,"restaurantId":1,"amount":299.0}
     ```
4. Pay:
   - POST `/api/payment/{orderId}`

> Default DB creds: `root/1234` and DB url `jdbc:mysql://localhost:3306/fooddb` (change as needed).
