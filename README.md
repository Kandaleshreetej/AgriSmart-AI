# AgriSmart AI

AgriSmart AI is an agriculture-focused e-commerce/rental platform
built using Spring Boot, MySQL, JWT and React.

## Technologies

### Backend
- Java
- Spring Boot
- Spring Security
- JWT
- Hibernate / JPA
- MySQL
- Maven

### Frontend
- React.js
- Vite
- Bootstrap

## Backend Features

- User Registration/Login
- JWT Authentication
- Role-based Authorization
- Category CRUD
- Product CRUD
- Product Image Upload
- Product Search
- Category Filtering
- Price Filtering
- Location Filtering
- Shopping Cart
- Checkout
- Order Management
- Order Cancellation
- Admin Order Status Management

## Backend Setup

### 1. Clone repository

git clone YOUR_GITHUB_REPOSITORY_URL

### 2. Create MySQL database

CREATE DATABASE agrismart_ai;

### 3. Import database

Import:

database/agrismart_ai.sql

### 4. Configure application

Copy:

application-example.properties

to:

application.properties

Then update:

spring.datasource.username
spring.datasource.password
jwt.secret

### 5. Run backend

Using Maven:

./mvnw spring-boot:run

Windows:

mvnw.cmd spring-boot:run

Backend runs on:

http://localhost:8082

## API Base URL

http://localhost:8082/api

## Frontend

Frontend will be located inside:

frontend/

Frontend should connect to:

http://localhost:8082/api