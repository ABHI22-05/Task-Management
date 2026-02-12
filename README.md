# Task Management API

A RESTful Task Management API built with Spring Boot demonstrating core concepts including REST controllers, data persistence, validation, error handling, and comprehensive testing.

## 🎯 Project Overview

This project is a fully functional Task Management API that allows users to create, read, update, and delete tasks with various filtering and search capabilities.

### Features

- ✅ Complete CRUD operations for tasks
- ✅ Task status management (PENDING, IN_PROGRESS, COMPLETED, CANCELLED)
- ✅ Priority levels (LOW, MEDIUM, HIGH, URGENT)
- ✅ Search and filter capabilities
- ✅ Task statistics and analytics
- ✅ Comprehensive validation
- ✅ Global error handling
- ✅ Full test coverage (Unit & Integration tests)
- ✅ H2 in-memory database
- ✅ RESTful API design

## 🛠️ Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.2
- **Spring Data JPA**: For data persistence
- **H2 Database**: In-memory database
- **Lombok**: Reduce boilerplate code
- **Maven**: Build tool
- **JUnit 5**: Unit testing
- **Mockito**: Mocking framework
- **REST Assured**: API testing

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Git

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd task-management-api
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access H2 Console (Optional)

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: (leave blank)

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/tasks
```

### Endpoints

#### 1. Create Task
**POST** `/api/tasks`

**Request Body:**
```json
{
  "title": "Complete project documentation",
  "description": "Write comprehensive README and API docs",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2026-02-20T10:00:00"
}
```

**Response:** `201 Created`
```json
{
  "success": true,
  "message": "Task created successfully",
  "data": {
    "id": 1,
    "title": "Complete project documentation",
    "description": "Write comprehensive README and API docs",
    "status": "PENDING",
    "priority": "HIGH",
    "dueDate": "2026-02-20T10:00:00",
    "createdAt": "2026-02-13T04:30:00",
    "updatedAt": "2026-02-13T04:30:00",
    "completedAt": null
  },
  "timestamp": "2026-02-13T04:30:00"
}
```

#### 2. Get All Tasks
**GET** `/api/tasks`

**Response:** `200 OK`
```json
{
  "success": true,
  "message": "Tasks retrieved successfully",
  "data": [
    {
      "id": 1,
      "title": "Complete project documentation",
      "status": "PENDING",
      "priority": "HIGH",
      ...
    }
  ],
  "timestamp": "2026-02-13T04:30:00"
}
```

#### 3. Get Task by ID
**GET** `/api/tasks/{id}`

**Response:** `200 OK` or `404 Not Found`

#### 4. Update Task
**PUT** `/api/tasks/{id}`

**Request Body:**
```json
{
  "title": "Updated task title",
  "status": "COMPLETED",
  "priority": "MEDIUM"
}
```

**Response:** `200 OK`

#### 5. Delete Task
**DELETE** `/api/tasks/{id}`

**Response:** `200 OK`

#### 6. Get Tasks by Status
**GET** `/api/tasks/status/{status}`

Valid statuses: `PENDING`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`

**Example:** `/api/tasks/status/PENDING`

#### 7. Get Tasks by Priority
**GET** `/api/tasks/priority/{priority}`

Valid priorities: `LOW`, `MEDIUM`, `HIGH`, `URGENT`

**Example:** `/api/tasks/priority/HIGH`

#### 8. Search Tasks
**GET** `/api/tasks/search?keyword={keyword}`

**Example:** `/api/tasks/search?keyword=documentation`

#### 9. Get Overdue Tasks
**GET** `/api/tasks/overdue`

Returns all tasks that are past their due date and not completed.

#### 10. Get Task Statistics
**GET** `/api/tasks/statistics`

**Response:**
```json
{
  "success": true,
  "message": "Statistics retrieved successfully",
  "data": {
    "totalTasks": 10,
    "pendingTasks": 3,
    "inProgressTasks": 2,
    "completedTasks": 4,
    "cancelledTasks": 1,
    "overdueTasks": 2
  },
  "timestamp": "2026-02-13T04:30:00"
}
```

## 🧪 Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=TaskServiceTest
mvn test -Dtest=TaskControllerIntegrationTest
```

### Test Coverage
- **Unit Tests**: Service layer with Mockito
- **Integration Tests**: Full stack testing with MockMvc
- **Test Cases**: 20+ comprehensive test scenarios

## 📁 Project Structure

```
task-management-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/taskmanagement/
│   │   │   ├── controller/
│   │   │   │   └── TaskController.java
│   │   │   ├── service/
│   │   │   │   └── TaskService.java
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java
│   │   │   ├── model/
│   │   │   │   └── Task.java
│   │   │   ├── dto/
│   │   │   │   ├── TaskDTO.java
│   │   │   │   └── ApiResponse.java
│   │   │   ├── exception/
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   ├── ErrorResponse.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── TaskManagementApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/taskmanagement/
│           ├── service/
│           │   └── TaskServiceTest.java
│           └── controller/
│               └── TaskControllerIntegrationTest.java
├── pom.xml
└── README.md
```

## 🎓 Learning Objectives Demonstrated

### ✅ Spring Boot Setup
- Maven project configuration
- Dependency management
- Application properties configuration

### ✅ REST API Development
- RESTful endpoint design
- Proper HTTP methods (GET, POST, PUT, DELETE)
- Request/Response handling
- Path variables and query parameters

### ✅ Data Persistence
- JPA entity mapping
- Repository pattern
- Custom query methods
- JPQL queries
- Transaction management

### ✅ Validation
- Bean validation annotations (@NotBlank, @Size)
- Custom validation messages
- DTO pattern for data transfer

### ✅ Error Handling
- Global exception handler
- Custom exceptions
- Standardized error responses
- HTTP status codes

### ✅ Testing
- Unit tests with JUnit 5 and Mockito
- Integration tests with MockMvc
- Test coverage for all layers
- Assertion libraries (AssertJ, Hamcrest)

## 🔧 Configuration

### Application Properties

Key configurations in `application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:h2:mem:taskdb
spring.jpa.hibernate.ddl-auto=update

# H2 Console
spring.h2.console.enabled=true

# Logging
logging.level.com.example.taskmanagement=DEBUG
```

## 🐛 Error Handling

The API uses a global exception handler that returns standardized error responses:

### Validation Error Example
```json
{
  "timestamp": "2026-02-13T04:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Invalid input data",
  "path": "/api/tasks",
  "validationErrors": {
    "title": "Title must be between 3 and 100 characters"
  }
}
```

### Not Found Error Example
```json
{
  "timestamp": "2026-02-13T04:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Task not found with id: 999",
  "path": "/api/tasks/999"
}
```

## 📊 Data Model

### Task Entity

| Field | Type | Constraints | Description |
|-------|------|-------------|-------------|
| id | Long | Primary Key, Auto-generated | Unique identifier |
| title | String | Required, 3-100 chars | Task title |
| description | String | Optional, max 500 chars | Task description |
| status | Enum | Required | PENDING, IN_PROGRESS, COMPLETED, CANCELLED |
| priority | Enum | Required | LOW, MEDIUM, HIGH, URGENT |
| dueDate | LocalDateTime | Optional | Task deadline |
| createdAt | LocalDateTime | Auto-generated | Creation timestamp |
| updatedAt | LocalDateTime | Auto-updated | Last update timestamp |
| completedAt | LocalDateTime | Auto-set | Completion timestamp |

## 🚀 Deployment

### Build Production JAR
```bash
mvn clean package -DskipTests
```

The JAR file will be created in `target/task-management-api-1.0.0.jar`

### Run Production JAR
```bash
java -jar target/task-management-api-1.0.0.jar
```

## 📝 Best Practices Implemented

1. **Separation of Concerns**: Controller, Service, Repository layers
2. **DTO Pattern**: Separate DTOs for request/response
3. **Exception Handling**: Centralized error handling
4. **Validation**: Input validation at controller level
5. **Logging**: Comprehensive logging with SLF4J
6. **Testing**: High test coverage with unit and integration tests
7. **RESTful Design**: Proper HTTP methods and status codes
8. **Documentation**: Clear API documentation and code comments

## 🤝 Contributing

This is an educational project. Feel free to fork and experiment!

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Author

Student Assignment - Spring Boot Task Management API

## 📞 Support

For questions or issues, please refer to the course materials or contact your instructor.

---

**Happy Coding! 🎉**
