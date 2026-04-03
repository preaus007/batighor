# Batighor - Library Management System (Backend)

Batighor is a full-stack book store application built as a comprehensive learning project to master the **Spring Boot** ecosystem. This repository contains the backend RESTful API, designed with a focus on modular architecture, efficient database management, and industry-standard coding practices.

## 🚀 Project Overview
The goal of this project was to transition from fundamental backend concepts to building a production-ready system. It features a robust administrative dashboard, an automated checkout flow, and complex data relationships between books, authors, and categories.

## 🛠 Tech Stack
* **Framework:** Spring Boot (Java)
* **Database:** PostgreSQL
* **Persistence:** Spring Data JPA / Hibernate
* **Security:** Spring Security (with Swagger UI integration)
* **API Documentation:** SpringDoc OpenAPI (Swagger)
* **Build Tool:** Maven

## ✨ Key Features
* **Book & Inventory Management:** Full CRUD operations with support for complex metadata (categories, banners, and author details).
* **Advanced Leave Logic:** A specialized module for HR management that handles custom date calculations, accounting for weekends and holiday "sandwich rules."
* **Admin Analytics:** Backend support for a dashboard providing insights into sales and inventory status.
* **DTO Mapping:** Clean separation between the database layer and the API layer using Data Transfer Objects to ensure data integrity and security.
* **Performance Optimization:** Strategic use of JPA queries to prevent the N+1 problem and optimize database interactions.

## 📂 Project Structure
```text
src/main/java/com/bookshop/batighor/
├── config/         # Security and Swagger configurations
├── controller/     # REST API Endpoints
├── dto/            # Data Transfer Objects for request/response handling
├── entity/         # JPA/Hibernate Database Models
├── repository/     # Data Access Layer
└── service/        # Business Logic Implementation
```

## ⚙️ Getting Started

### Prerequisites
* JDK 17 or higher
* Maven 3.6+
* PostgreSQL 15+

### Installation & Setup
1. **Clone the repository:**
   ```bash
   git clone https://github.com/preaus007/batighor.git
   cd batighor
   ```

2. **Configure Database:**
   Update `src/main/resources/application.properties` with your PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/batighor_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

## 📖 API Documentation
Once the application is running, you can explore and test the API endpoints through the Swagger UI:
* **URL:** `http://localhost:8080/api/v1/swagger-ui/index.html`

## 📝 Learning Objectives
This project served as a hands-on exploration of:
* Building scalable RESTful services.
* Integrating Spring Security for protected endpoints.
* Managing relational data with Spring Data JPA.
* Implementing custom business logic for real-world scenarios.