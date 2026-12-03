# Task Management CRUD API
Spring Boot, Spring Data JPA, MySQL, Java 17+, Maven.

## Setup
1. Install Java 17 or 21, Maven and MySQL 8. Start MySQL.
2. Execute `database.sql` in MySQL Workbench or phpMyAdmin.
3. Default credentials are root with an empty password. If different, set environment variables (PowerShell):
   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_password"
   ```
   Set DB_URL if using a different port or database.
4. From the project directory run:
   ```sh
   mvn clean package
   mvn spring-boot:run
   ```
   Hibernate creates the tasks table automatically. API runs at http://localhost:8080.

## Endpoints
| Method | Path | Success |
|---|---|---|
| POST | /api/tasks | 201 |
| GET | /api/tasks | 200 |
| GET | /api/tasks/{id} | 200 |
| PUT | /api/tasks/{id} | 200 |
| DELETE | /api/tasks/{id} | 204 |

Example JSON for POST and PUT:
```json
{"title":"Learn Spring Boot","description":"Build CRUD API","completed":false}
```
PUT replaces editable fields. Blank titles return 400; missing IDs return 404.

## Testing
Import `Task-API.postman_collection.json` into Postman and run the collection in order. The create request stores the generated ID automatically. The collection checks all CRUD operations, deletion and validation. Alternatively run `curl http://localhost:8080/api/tasks`.

## Architecture
Controller -> Service -> Repository -> MySQL. Task entity maps to the tasks table. GlobalExceptionHandler handles missing tasks and validation errors.

## Verification
Postman tests are provided; live execution requires a running MySQL server and Maven dependencies.
