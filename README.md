# bizflow-business-management-system
A production-oriented Business Management System built with Java, Spring Boot, React, TypeScript, and PostgreSQL, featuring modular monolith architecture, JWT authentication, role-based access control, and business operations management.

# BizFlow – Business Management System

**BizFlow** is a full-stack Business Management System designed to help businesses manage their day-to-day operations through a centralized platform.

The project is being developed using modern software engineering practices, focusing on clean architecture, security, maintainability, scalability, and real-world business requirements.

## 🚀 Tech Stack

### Backend
- Java 21
- Spring Boot 4
- Spring Data JPA
- Hibernate
- Spring Security
- JWT Authentication
- Maven

### Frontend
- React
- TypeScript
- Next.js (planned)

### Database & Infrastructure
- PostgreSQL
- Flyway Database Migration
- Docker & Docker Compose

### Testing & DevOps
- JUnit 5
- Mockito
- Playwright
- GitHub Actions (planned)

## 🏗️ Architecture

BizFlow follows a **Modular Monolith Architecture**.

The application is organized into independent business modules within a single deployable application.

Planned modules:

- Authentication & Authorization
- User Management
- Product Management
- Category Management
- Customer Management
- Inventory Management
- Sales Management

### Backend Package Structure

```text
com.bizflow
├── common
│   ├── exception
│   ├── response
│   └── util
├── config
├── security
└── modules
    ├── auth
    ├── user
    ├── product
    ├── category
    ├── customer
    ├── inventory
    └── sales
```

## ✨ Key Features

### Implemented
- Spring Boot backend initialization
- PostgreSQL database integration
- Docker-based PostgreSQL setup
- Flyway database migrations
- User and role entities
- User and role repositories
- User service layer
- User REST API endpoints
- Initial role configuration (ADMIN, MANAGER, STAFF)

### In Progress
- JWT authentication
- Secure user registration and login
- BCrypt password encryption
- Role-based access control
- Global exception handling
- Request validation

### Planned
- Product and category management
- Customer management
- Inventory tracking
- Sales management
- React and TypeScript frontend
- Automated testing
- Dockerized application deployment
- CI/CD pipeline

## 🗄️ Database

BizFlow uses PostgreSQL as its primary relational database.

Flyway manages database schema changes through version-controlled SQL migration scripts.

Initial database tables:

- `users`
- `roles`

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

- Java 21
- Docker Desktop
- Git
- Maven (optional, as the project includes Maven Wrapper)

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/bizflow-business-management-system.git
```

```bash
cd bizflow-business-management-system
```

### 2. Start PostgreSQL

Start the PostgreSQL database using Docker Compose:

```bash
docker compose up -d
```

### 3. Run the Backend

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend application runs at:

`http://localhost:8080`

### 4. Run Tests

```bash
./mvnw clean test
```

## 🔐 Security

Security is a core part of the BizFlow development roadmap.

Planned security capabilities include:

- JWT-based authentication
- BCrypt password hashing
- Role-based authorization
- Secure REST API endpoints
- Environment-based secret management

## 🛠️ Development Approach

This project is being developed with an emphasis on:

- Modular Monolith Architecture
- Separation of concerns
- RESTful API design
- Database normalization
- Version-controlled database migrations
- Secure coding practices
- Automated testing
- Maintainable and reusable code

## 📌 Project Status

**Currently under active development.**

New features and improvements are being implemented incrementally.

## 👩‍💻 Author

Developed as a full-stack software engineering portfolio project.

## 📄 License

This project is currently intended for educational and portfolio purposes. A formal license may be added later.
