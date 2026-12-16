Conflict-Resolved Data Update System

Project Overview

A Spring Boot backend application that manages shared records with conflict detection and resolution using optimistic locking.

The system supports role-based authentication for USER and ADMIN accounts and stores conflict history in MongoDB.

Technologies Used

- Java
- Spring Boot
- Spring Security
- JWT Authentication
- MongoDB Atlas
- Maven
- Swagger / OpenAPI

Key Features

- User registration and login
- JWT-based authentication
- USER and ADMIN role-based authorization
- Shared record creation, retrieval, update and deletion
- Optimistic locking using record versions
- Conflict detection for stale updates
- Persistent conflict history
- ADMIN conflict monitoring

Backend Setup

Prerequisites

- Java (compatible with the project configuration)
- Maven
- MongoDB Atlas account

Configuration

Configure the following environment variables:

- "SPRING_DATA_MONGODB_URI"
- "JWT_SECRET"
- "JWT_EXPIRATION"
- "ADMIN_EMAIL"
- "ADMIN_PASSWORD"
- "ADMIN_USERNAME"

Do not commit passwords, database credentials or JWT secrets to GitHub.

Run the Application

Windows PowerShell:

.\mvnw.cmd spring-boot:run

Swagger API Documentation

After starting the application locally:

http://localhost:8082/swagger-ui/index.html

Database

MongoDB is used to store user accounts, shared records and conflict history.

Project Status

Backend implementation and local testing completed. Deployment status: update after successful Render deployment.