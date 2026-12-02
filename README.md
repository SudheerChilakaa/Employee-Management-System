# Employee Management System

A Spring Boot and MySQL employee management backend with REST APIs for users, employees, departments, attendance, leave requests, employee documents, and activity logs.

## Tech stack

- Java (Maven compiler target: Java 8)
- Spring Boot 2.7.18
- Spring Web, Spring Data JPA, Spring Security
- JWT authentication (`jjwt`)
- MySQL
- Maven
- JSP entry page; Maven WAR packaging

## Features

- User registration and login
- Employee and department management
- Attendance check-in, check-out, and reports
- Leave applications, approvals, and rejections
- Employee document upload, listing, and deletion
- Activity logs

## Prerequisites

- A compatible JDK and Maven (or use the included Maven wrapper)
- MySQL Server
- An API client such as Postman for testing endpoints

## Local setup

1. Clone the repository:

   ```bash
   git clone <YOUR_REPOSITORY_URL>
   cd Employee-Management-System
   ```

2. Create a MySQL database:

   ```sql
   CREATE DATABASE employee_management;
   ```

3. Copy `src/main/resources/application-example.properties` to `src/main/resources/application.properties`.

4. Supply your own MySQL credentials and JWT secret. The example configuration uses environment variables:

   ```properties
   spring.datasource.username=${DB_USERNAME:root}
   spring.datasource.password=${DB_PASSWORD:}
   jwt.secret=${JWT_SECRET}
   ```

   Set `DB_USERNAME`, `DB_PASSWORD`, and `JWT_SECRET` in your environment, or replace the placeholders **only in your ignored local** `application.properties`. Use a strong random JWT secret compatible with HS256 (at least 32 bytes of key material). Never commit secrets.

5. From the project root, run on Windows:

   ```bat
   mvnw.cmd spring-boot:run
   ```

   Or on macOS/Linux:

   ```bash
   ./mvnw spring-boot:run
   ```

   Alternatively, import the Maven project into Spring Tool Suite (STS) and run the Spring Boot application.

6. The configured base URL is:

   ```text
   http://localhost:9090/empmanagement
   ```

   The base URL is **not** necessarily a health-check endpoint. Use an actual API route to test the application.

> **Database note:** `spring.jpa.hibernate.ddl-auto=update` can create/update tables, but it does not create the MySQL database itself. Ensure MySQL is running and the configured account has appropriate permissions.

## API overview

All paths below are relative to `http://localhost:9090/empmanagement`.

| Module | Base path | Example operations |
| --- | --- | --- |
| Users | `/api/users` | `POST /registration`, `POST /login`, GET, PUT, DELETE |
| Employees | `/api/employees` | Create, list, get, update, delete; `POST /reset-password` |
| Departments | `/api/departments` | Create, list, get, update, delete |
| Attendance | `/api/attendance` | `POST /checkin`, `POST /checkout`, GET reports |
| Leave requests | `/api/leaves` | `POST /apply`, `PUT /approve/{id}`, `PUT /reject/{id}` |
| Documents | `/api/employee-documents` | `POST /{empId}/upload`, GET, DELETE |
| Activity logs | `/api/logs` | POST and GET operations |

Example login URL:

```text
POST http://localhost:9090/empmanagement/api/users/login
```

Check the controller classes and DTOs for required request bodies, query parameters, and role restrictions. Protected endpoints may require a JWT bearer token.

## Project structure

```text
src/main/
├── java/com/sudheer/emp_management/
│   ├── config/
│   ├── controller/
│   ├── dtos/
│   ├── entity/
│   ├── repository/
│   └── service/
├── resources/
│   └── application-example.properties
└── webapp/
    └── index.jsp
```

## Security and project status

- Do not commit `application.properties`, `.env`, database passwords, or JWT secrets.
- Review authorization on `/api/users/**` before deploying: the current security configuration permits these routes broadly.
- The employee password-reset flow should be protected with identity verification or a reset token before production use.
- Review any default passwords and CORS settings for your deployment environment.
- The repository includes API implementations, but successful startup and complete API behavior must be verified locally; automated tests were not included in the reviewed ZIP.

## Contributing

Create a branch for changes, test locally, and open a pull request. Do not include real credentials in commits or screenshots.
