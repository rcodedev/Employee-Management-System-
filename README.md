# Employee Management System

A full-stack Employee Management System built with **Java 17**, **Spring Boot 3.5.16**, **Spring Data JPA (Hibernate)**, **MySQL**, and a **HTML / CSS / JavaScript** frontend.

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.5.16 (Spring Web, Spring Data JPA, Validation, Lombok)
- **Database:** MySQL 8 (`employee_management_db`)
- **Build Tool:** Maven (`mvnw` / `mvnw.cmd`)
- **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API)

## Project Structure

```text
Employee Management System/
├── src/main/java/com/example/ems/
│   ├── EmployeeManagementSystemApplication.java
│   ├── controller/
│   │   └── EmployeeController.java
│   ├── dto/
│   │   └── EmployeePageResponse.java
│   ├── entity/
│   │   └── Employee.java
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java
│   │   └── ResourceNotFoundException.java
│   ├── repository/
│   │   └── EmployeeRepository.java
│   └── service/
│       ├── EmployeeService.java
│       └── EmployeeServiceImpl.java
├── src/main/resources/
│   └── application.properties
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
└── pom.xml
```

## Getting Started

### 1. Create the MySQL Database

```sql
CREATE DATABASE employee_management_db;
```

### 2. Configure Database Credentials

`src/main/resources/application.properties` imports an optional gitignored file `src/main/resources/application-local.properties`. Create `src/main/resources/application-local.properties` locally with your MySQL password (do not commit your real password):

```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 3. Build & Run the Backend

On Windows:

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run
```

The backend runs on `http://localhost:8080`.

### 4. Run the Frontend

Serve the `frontend/` directory on `http://127.0.0.1:5500` (matching `@CrossOrigin(origins = "http://127.0.0.1:5500")` in `EmployeeController`):

- **VS Code:** Open `frontend/index.html` with **Live Server**, or
- **Python:**
  ```powershell
  python -m http.server 5500 --bind 127.0.0.1 -d frontend
  ```

Open `http://127.0.0.1:5500/index.html` in your browser.

## REST API Endpoints (`/api/employees`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/employees` | Create a new employee (`201 Created`) |
| `GET` | `/api/employees` | Get all employees (`200 OK`) |
| `GET` | `/api/employees/{id}` | Get an employee by ID (`200 OK` or `404 Not Found`) |
| `PUT` | `/api/employees/{id}` | Update an employee by ID (`200 OK`) |
| `DELETE` | `/api/employees/{id}` | Delete an employee by ID (`204 No Content`) |
| `GET` | `/api/employees/search?name=...` | Search employees by first name (case-insensitive) |
| `GET` | `/api/employees/department?department=...` | Filter employees by department (case-insensitive) |
| `GET` | `/api/employees/paginated?page=0&size=5&sortBy=id&direction=asc` | Paginated and sorted employees wrapped in `EmployeePageResponse` |

### Sample Request Body (`POST` / `PUT`)

```json
{
  "firstName": "Rahul",
  "lastName": "K",
  "email": "rahul@gmail.com",
  "department": "IT",
  "salary": 35000
}
```

## Validation & Error Handling

- **Validation (`400 Bad Request`):** `firstName`, `lastName`, `email`, and `department` cannot be blank; `email` must be valid and unique; `salary` must be positive (`> 0`). Returns a JSON map of field names to error messages.
- **Not Found (`404 Not Found`):** Missing employee IDs return `{"message": "Employee not found with ID: <id>"}`.
- **Unexpected Errors (`500 Internal Server Error`):** Handled centrally by `GlobalExceptionHandler`.
