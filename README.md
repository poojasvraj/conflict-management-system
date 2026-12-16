Conflict-Resolved Data Update System

Backend – FSD-47 Assignment

A Spring Boot REST API application that provides secure shared-record management with JWT authentication, role-based authorization, optimistic locking, and persistent conflict history using MongoDB.

---

1. Project Overview

The Conflict-Resolved Data Update System is designed to prevent data conflicts when multiple users update the same shared record.

The system detects stale updates using version numbers and prevents users from silently overwriting changes made by others.

Key Features

- User registration and login.
- JWT-based authentication.
- Role-based authorization using USER and ADMIN roles.
- Shared record creation and retrieval.
- Record updating with optimistic locking.
- Conflict detection and prevention.
- Persistent conflict history in MongoDB.
- Administrator access to all records and conflict history.
- REST API documentation using Swagger UI.

---

2. Technology Stack

Component| Technology
Programming Language| Java
Backend Framework| Spring Boot 3.4.5
Build Tool| Maven
Database| MongoDB Atlas
Security| Spring Security
Authentication| JWT
Password Encryption| BCrypt
API Documentation| Swagger / OpenAPI
Deployment Platform| Render
Version Control| Git and GitHub

---

3. Live Deployment

Backend Base URL

https://conflict-management-systems.onrender.com

Swagger UI

https://conflict-management-systems.onrender.com/swagger-ui/index.html

OpenAPI Documentation

https://conflict-management-systems.onrender.com/v3/api-docs

Local Development URL

http://localhost:8082

Local Swagger UI

http://localhost:8082/swagger-ui/index.html

Note: The free Render instance may spin down after inactivity, causing a delay when the application receives its first request.

---

4. Backend API Endpoints

The following 10 endpoints are verified against the deployed Swagger UI.

A. Record Controller

Base path: "/api/records"

HTTP Method| API Endpoint| Description
GET| "/api/records"| Retrieve all records
GET| "/api/records/{id}"| Retrieve a record by ID
POST| "/api/records"| Create a new record
PUT| "/api/records/{id}"| Update an existing record
DELETE| "/api/records/{id}"| Delete a record

B. Authentication Controller

Base path: "/api/auth"

HTTP Method| API Endpoint| Description
POST| "/api/auth/register"| Register a new user
POST| "/api/auth/login"| Authenticate a user and generate JWT

C. Admin Controller

Base path: "/api/admin"

HTTP Method| API Endpoint| Description
GET| "/api/admin/records"| Retrieve all records
GET| "/api/admin/conflicts"| Retrieve all conflict history
GET| "/api/admin/conflicts/{id}"| Retrieve conflict details by ID

---

5. API Request Examples

The following examples illustrate the API request formats. Refer to Swagger UI for the exact request schema and required fields.

5.1 User Registration

POST "/api/auth/register"

Example request:

{
  "username": "user1",
  "email": "user1@example.com",
  "password": "YourPassword123"
}

Description:

- Creates a new user account.
- Public registration creates a USER account.

5.2 User Login

POST "/api/auth/login"

Example request:

{
  "email": "user1@example.com",
  "password": "YourPassword123"
}

Description:

- Authenticates the user.
- Generates a JWT token after successful authentication.
- Returns the token and user information.

Example response structure:

{
  "token": "<JWT_TOKEN>",
  "tokenType": "Bearer",
  "username": "user1",
  "role": "USER"
}

5.3 Create Record

POST "/api/records"

Creates a new shared record.

Example request:

{
  "title": "Project Status",
  "description": "Initial project record",
  "status": "PENDING"
}

5.4 Retrieve All Records

GET "/api/records"

Retrieves the available shared records.

5.5 Retrieve Record by ID

GET "/api/records/{id}"

Retrieves an individual record using its unique ID.

5.6 Update Record

PUT "/api/records/{id}"

Updates a record using its expected version.

Example request:

{
  "title": "Updated Project Status",
  "description": "Updated project information",
  "status": "APPROVED",
  "expectedVersion": 1
}

Description:

- Checks the expected version against the current database version.
- Updates the record if the versions match.
- Rejects stale updates if the versions do not match.
- Saves conflict details in the database.

5.7 Delete Record

DELETE "/api/records/{id}"

Deletes an existing record. Access is restricted to ADMIN users.

5.8 Admin – Retrieve All Records

GET "/api/admin/records"

Allows administrators to retrieve all shared records.

5.9 Admin – Retrieve All Conflicts

GET "/api/admin/conflicts"

Allows administrators to view the persisted conflict history.

5.10 Admin – Retrieve Conflict by ID

GET "/api/admin/conflicts/{id}"

Retrieves an individual conflict-history entry.

---

6. Authentication and Authorization

The application uses JWT-based authentication.

After successful login, the backend generates a JWT token.

For protected API requests, include the following HTTP header:

Authorization: Bearer <JWT_TOKEN>

User Roles and Permissions

Role| Permissions
USER| Register, login, retrieve records, create records, update records
ADMIN| Login, retrieve all records, delete records, view conflict history

ADMIN accounts are provisioned separately through the administrator bootstrap configuration.

Public registration creates USER accounts.

---

7. Conflict Detection and Optimistic Locking

The application implements optimistic locking using a version field.

Conflict Detection Workflow

1. A user retrieves a shared record.
2. The backend returns the current record version.
3. The user submits an update with the expected version.
4. The backend checks the current version in MongoDB.
5. If the versions match, the update succeeds and the version increments.
6. If the versions do not match, the update is rejected.
7. The conflict details are stored in MongoDB.
8. ADMIN users can retrieve the conflict history.

Example Scenario

Operation| Version
Initial record created| 1
User A reads the record| 1
User B updates the record| 2
User A submits an update with version 1| Rejected
Conflict history| Saved in MongoDB

The API returns "409 Conflict" when a version mismatch occurs.

This prevents lost updates and silent overwriting of shared data.

---

8. Database Structure

The application uses MongoDB Atlas for persistent storage.

Users Collection

Stores user account information:

- User ID
- Username
- Email
- Encrypted password
- Role

Records Collection

Stores shared record information:

- Record ID
- Title
- Description
- Status
- Version
- Updated by
- Updated timestamp

Conflicts Collection

Stores conflict history:

- Record ID
- Attempted by
- Attempted title
- Attempted description
- Attempted status
- Expected version
- Actual version
- Conflict reason
- Creation timestamp

---

9. Environment Variables

Sensitive application configuration is provided through environment variables.

Variable| Description
"SPRING_DATA_MONGODB_URI"| MongoDB Atlas connection string
"JWT_SECRET"| JWT signing secret
"JWT_EXPIRATION"| JWT token expiration duration
"ADMIN_EMAIL"| Initial administrator email
"ADMIN_PASSWORD"| Initial administrator password
"ADMIN_USERNAME"| Initial administrator username
"PORT"| Application server port

Security Note:

- Do not commit database credentials to GitHub.
- Do not expose JWT secrets.
- Do not commit administrator passwords.
- Configure production secrets in Render Environment Variables.

---

10. Running the Backend Locally

Prerequisites

- Java 17 or compatible configured JDK.
- Maven or Maven Wrapper.
- MongoDB Atlas account or MongoDB instance.
- Git.

Step 1: Clone the Repository

git clone <YOUR_GITHUB_REPOSITORY_URL>

Step 2: Navigate to the Project Folder

cd conflict-management-system

Use the actual repository folder name if it differs.

Step 3: Configure Environment Variables

Set the required environment variables before starting the application.

Do not share or commit their actual values.

Step 4: Run the Application

Windows PowerShell:

.\mvnw.cmd spring-boot:run

Linux/macOS:

./mvnw spring-boot:run

Step 5: Open Swagger UI

http://localhost:8082/swagger-ui/index.html

---

11. HTTP Status Codes

Status Code| Description
200| Request successful
201| Resource created
204| Resource deleted successfully
400| Invalid request or validation error
401| Unauthorized
403| Forbidden
404| Resource not found
409| Version conflict
500| Internal server error

---

12. API Testing

The backend APIs can be tested using Swagger UI.

Recommended testing sequence:

1. Register a USER account.
2. Log in using the registered account.
3. Copy the generated JWT token.
4. Authorize Swagger using the Bearer token.
5. Create a shared record.
6. Retrieve the record.
7. Update the record using its current version.
8. Attempt an update using an outdated version.
9. Verify the conflict response.
10. Log in as ADMIN.
11. Retrieve all records.
12. Retrieve conflict history.
13. Verify role-based access restrictions.
14. Test record deletion using ADMIN credentials.

---

13. Project Objective

The main objective of this project is to develop a secure shared-data management backend that prevents lost updates through optimistic locking and maintains persistent conflict history.

Project Name: Conflict-Resolved Data Update System

Assignment: FSD-47

Backend: Spring Boot REST API

Database: MongoDB Atlas

Deployment: Render

API Documentation: Swagger UI