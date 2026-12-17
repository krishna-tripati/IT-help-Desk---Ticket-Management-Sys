# IT Helpdesk & Ticket Management System

## Project Overview

The **IT Helpdesk & Ticket Management System** is a backend application developed using Java and Spring Boot to manage IT support requests within an organization.

Employees can raise support tickets, administrators can assign tickets to suitable technicians, and technicians can manage and resolve assigned issues.

The application implements JWT-based authentication, role-based authorization, and ticket lifecycle management to ensure secure and organized issue handling.

## Technologies Used

- **Backend:** Java, Spring Boot
- **Security:** Spring Security, JWT Authentication
- **ORM:** Spring Data JPA, Hibernate
- **Database:** MySQL
- **Build Tool:** Maven
- **API Testing:** Postman
- **Version Control:** Git and GitHub

## User Roles

The application supports three roles:

| Role | Responsibilities |
|---|---|
| EMPLOYEE | Create tickets, view personal tickets, close resolved tickets |
| ADMIN | Manage categories, technician profiles, technician-category mappings, and assign tickets |
| TECHNICIAN | View assigned tickets, start working, and resolve issues |

## Key Features

### 1. Authentication and Authorization
- User registration and login.
- Password encryption using BCrypt.
- JWT-based authentication.
- Role-based access control using Spring Security.
- Secure REST API endpoints.

### 2. Employee Management
- Register and authenticate employees.
- View personal profile.
- Create support tickets using the logged-in user's identity.
- View only their own tickets.
- Close resolved tickets.

### 3. Category Management
- Create and manage ticket categories.
- Prevent duplicate category names.
- Activate and deactivate categories.
- Allow ticket creation only for active categories.

### 4. Technician Management
- Create technician profiles.
- Manage technician availability.
- Assign categories to technicians.
- Prevent duplicate technician-category mappings.

### 5. Ticket Management
- Create tickets with title, description, category, and priority.
- Assign technicians based on category mapping and availability.
- View tickets by status.
- Track ticket creation and update timestamps.

### 6. Technician Ticket Management
- View only tickets assigned to the logged-in technician.
- Start working on assigned tickets.
- Resolve issues after completing the work.
- Validate ticket ownership before changing ticket status.

### 7. Admin Ticket Management
- View all tickets.
- View open, resolved, and closed tickets.
- Assign available technicians to tickets.
- Validate technician availability and category mapping.

## Ticket Lifecycle

The ticket follows this workflow:

```text
OPEN
  |
  v
ASSIGNED
  |
  v
IN_PROGRESS
  |
  v
RESOLVED
  |
  v
CLOSED
```

| Status | Description |
|---|---|
| OPEN | Employee creates a new ticket |
| ASSIGNED | Admin assigns a technician |
| IN_PROGRESS | Technician starts working |
| RESOLVED | Technician resolves the issue |
| CLOSED | Employee confirms and closes the ticket |

## Project Architecture

The application follows a layered architecture:

```text
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
MySQL Database
```

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic and validations.
- **Repository:** Handles database operations using Spring Data JPA.
- **Entity:** Represents database tables and relationships.
- **DTO:** Transfers request and response data.
- **Security:** Handles authentication and authorization.

## Database Entities

The main entities include:

- User
- Category
- TechnicianProfile
- TechnicianCategory
- Ticket

Entity relationships are managed using JPA annotations such as `@OneToOne` and `@ManyToOne`.

## Security and Business Validations

- Employees can access only their own tickets.
- Technicians can access and update only tickets assigned to them.
- Only administrators can assign technicians.
- Technicians must be available and mapped to the ticket category before assignment.
- Tickets can only move through valid status transitions.
- Ticket creation uses the authenticated user's identity rather than an employee ID supplied by the frontend.

## API Testing

REST APIs are tested using Postman.

Authentication is performed using JWT Bearer tokens.

## How to Run the Project

### Prerequisites

- Java JDK
- Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Postman

### Steps

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database:

```sql
CREATE DATABASE it_helpdesk;
```

4. Configure your database credentials and JWT secret in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/it_helpdesk
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=YOUR_BASE64_ENCODED_SECRET
```

5. Build and run the application:

```bash
mvn clean install
```

Run the Spring Boot main application class.

6. Use Postman to register, log in, obtain a JWT token, and test the secured APIs.

**Security Note:** Never commit real database passwords or JWT secrets to GitHub. Use environment variables or a private configuration file.

## Future Enhancements

- React-based frontend.
- Ticket comments and communication between employees and technicians.
- Ticket history and audit tracking.
- Dashboard with ticket statistics.
- Email notifications.
- Application deployment.

## Author

Java Backend Developer | Spring Boot | REST API | Spring Security | MySQL
