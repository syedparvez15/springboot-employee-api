# Employee Management REST API

A production-grade REST API built with **Java 17**, **Spring Boot 3**, **Spring Security**, and **Spring Data JPA** — demonstrating enterprise backend development patterns used in real-world software projects.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Security | Spring Security (HTTP Basic, Role-based) |
| Persistence | Spring Data JPA + Hibernate |
| Database | H2 (in-memory, for demo) |
| Build Tool | Maven |
| Testing | JUnit 5 + Mockito |
| Code Style | Lombok |

---

## Features

- Full CRUD operations for Employee records
- Role-based access control (ADMIN / USER)
- Input validation with meaningful error messages
- Global exception handling with structured error responses
- Department-based filtering and keyword search
- Standardised API response wrapper
- Unit tests with Mockito
- H2 console for database inspection during development
- Sample data seeded on startup

---

## API Endpoints

| Method | Endpoint | Role Required | Description |
|---|---|---|---|
| GET | `/api/v1/employees` | USER, ADMIN | Get all employees |
| GET | `/api/v1/employees/{id}` | USER, ADMIN | Get employee by ID |
| POST | `/api/v1/employees` | ADMIN | Create new employee |
| PUT | `/api/v1/employees/{id}` | ADMIN | Update employee |
| DELETE | `/api/v1/employees/{id}` | ADMIN | Delete employee |
| GET | `/api/v1/employees/department/{dept}` | USER, ADMIN | Filter by department |
| GET | `/api/v1/employees/search?keyword=` | USER, ADMIN | Search employees |

---

## Running the Project

### Prerequisites
- Java 17+
- Maven 3.8+

### Steps

```bash
# Clone the repository
git clone https://github.com/syedparvez15/springboot-employee-api.git
cd springboot-employee-api

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

### Default Credentials

| Username | Password | Role |
|---|---|---|
| `user` | `user123` | USER (read-only) |
| `admin` | `admin123` | ADMIN (full access) |

### H2 Database Console
Access at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:employeedb`
- Username: `sa`
- Password: *(leave blank)*

---

## Sample Requests

### Create an Employee
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -u admin:admin123 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Arjun",
    "lastName": "Sharma",
    "email": "arjun.sharma@company.com",
    "department": "Engineering",
    "designation": "Software Developer",
    "dateOfJoining": "2024-01-15"
  }'
```

### Get All Employees
```bash
curl http://localhost:8080/api/v1/employees -u user:user123
```

### Search Employees
```bash
curl "http://localhost:8080/api/v1/employees/search?keyword=engineering" -u user:user123
```

### Sample Response
```json
{
  "success": true,
  "message": "Employee created successfully",
  "data": {
    "id": 1,
    "firstName": "Arjun",
    "lastName": "Sharma",
    "email": "arjun.sharma@company.com",
    "department": "Engineering",
    "designation": "Software Developer",
    "dateOfJoining": "2024-01-15",
    "status": "ACTIVE",
    "createdAt": "2026-05-17T10:30:00",
    "updatedAt": "2026-05-17T10:30:00"
  },
  "timestamp": "2026-05-17T10:30:00"
}
```

---

## Project Structure

```
src/
├── main/
│   ├── java/com/syedparvez/employeeapi/
│   │   ├── EmployeeApiApplication.java
│   │   ├── config/
│   │   │   ├── SecurityConfig.java
│   │   │   └── DataInitializer.java
│   │   ├── controller/
│   │   │   └── EmployeeController.java
│   │   ├── service/
│   │   │   └── EmployeeService.java
│   │   ├── repository/
│   │   │   └── EmployeeRepository.java
│   │   ├── model/
│   │   │   └── Employee.java
│   │   ├── dto/
│   │   │   ├── EmployeeDTO.java
│   │   │   └── ApiResponse.java
│   │   └── exception/
│   │       ├── GlobalExceptionHandler.java
│   │       ├── ResourceNotFoundException.java
│   │       └── DuplicateResourceException.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/syedparvez/employeeapi/
        └── EmployeeServiceTest.java
```

---

## Running Tests

```bash
mvn test
```

---

## Author

**Syed Parvez** — Senior Software Developer  
[LinkedIn](https://www.linkedin.com/in/syedparvez15/) · [GitHub](https://github.com/syedparvez15)
