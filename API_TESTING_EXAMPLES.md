# Task Management API - Testing Examples

This document provides examples of how to test the API using various tools.

## Using cURL

### 1. Create a Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete Spring Boot Assignment",
    "description": "Build a RESTful Task Management API",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "dueDate": "2026-02-20T23:59:59"
  }'
```

### 2. Get All Tasks
```bash
curl -X GET http://localhost:8080/api/tasks
```

### 3. Get Task by ID
```bash
curl -X GET http://localhost:8080/api/tasks/1
```

### 4. Update a Task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Task Title",
    "status": "COMPLETED"
  }'
```

### 5. Delete a Task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

### 6. Get Tasks by Status
```bash
curl -X GET http://localhost:8080/api/tasks/status/PENDING
```

### 7. Get Tasks by Priority
```bash
curl -X GET http://localhost:8080/api/tasks/priority/HIGH
```

### 8. Search Tasks
```bash
curl -X GET "http://localhost:8080/api/tasks/search?keyword=Spring"
```

### 9. Get Overdue Tasks
```bash
curl -X GET http://localhost:8080/api/tasks/overdue
```

### 10. Get Statistics
```bash
curl -X GET http://localhost:8080/api/tasks/statistics
```

## Using PowerShell (Windows)

### Create a Task
```powershell
$body = @{
    title = "PowerShell Test Task"
    description = "Testing API from PowerShell"
    status = "PENDING"
    priority = "MEDIUM"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/tasks" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

### Get All Tasks
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/tasks" -Method Get
```

### Update a Task
```powershell
$updateBody = @{
    title = "Updated from PowerShell"
    status = "COMPLETED"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/tasks/1" `
    -Method Put `
    -ContentType "application/json" `
    -Body $updateBody
```

## Using Postman

### Import Collection

Create a new collection in Postman with the following requests:

#### 1. Create Task
- **Method**: POST
- **URL**: `http://localhost:8080/api/tasks`
- **Headers**: `Content-Type: application/json`
- **Body** (raw JSON):
```json
{
  "title": "Postman Test Task",
  "description": "Testing from Postman",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2026-02-25T18:00:00"
}
```

#### 2. Get All Tasks
- **Method**: GET
- **URL**: `http://localhost:8080/api/tasks`

#### 3. Get Task by ID
- **Method**: GET
- **URL**: `http://localhost:8080/api/tasks/{{taskId}}`
- Use Postman variables to store task ID from create response

#### 4. Update Task
- **Method**: PUT
- **URL**: `http://localhost:8080/api/tasks/{{taskId}}`
- **Headers**: `Content-Type: application/json`
- **Body**:
```json
{
  "status": "COMPLETED"
}
```

#### 5. Delete Task
- **Method**: DELETE
- **URL**: `http://localhost:8080/api/tasks/{{taskId}}`

## Test Scenarios

### Scenario 1: Complete Task Lifecycle
```bash
# 1. Create a task
TASK_ID=$(curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Test Task", "priority": "HIGH"}' \
  | jq -r '.data.id')

# 2. Get the task
curl -X GET http://localhost:8080/api/tasks/$TASK_ID

# 3. Update to IN_PROGRESS
curl -X PUT http://localhost:8080/api/tasks/$TASK_ID \
  -H "Content-Type: application/json" \
  -d '{"status": "IN_PROGRESS"}'

# 4. Complete the task
curl -X PUT http://localhost:8080/api/tasks/$TASK_ID \
  -H "Content-Type: application/json" \
  -d '{"status": "COMPLETED"}'

# 5. Delete the task
curl -X DELETE http://localhost:8080/api/tasks/$TASK_ID
```

### Scenario 2: Validation Testing
```bash
# Test with invalid title (too short)
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "AB", "priority": "HIGH"}'
# Expected: 400 Bad Request with validation error

# Test with blank title
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "", "priority": "HIGH"}'
# Expected: 400 Bad Request

# Test with description too long (>500 chars)
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d "{\"title\": \"Test\", \"description\": \"$(printf 'A%.0s' {1..501})\"}"
# Expected: 400 Bad Request
```

### Scenario 3: Error Handling
```bash
# Test non-existent task
curl -X GET http://localhost:8080/api/tasks/99999
# Expected: 404 Not Found

# Test invalid status enum
curl -X GET http://localhost:8080/api/tasks/status/INVALID_STATUS
# Expected: 400 Bad Request
```

## Sample Data for Testing

### Create Multiple Tasks
```bash
# High priority urgent task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Fix critical bug",
    "description": "Production issue needs immediate attention",
    "status": "IN_PROGRESS",
    "priority": "URGENT",
    "dueDate": "2026-02-13T12:00:00"
  }'

# Medium priority task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Code review",
    "description": "Review pull requests",
    "status": "PENDING",
    "priority": "MEDIUM",
    "dueDate": "2026-02-15T17:00:00"
  }'

# Low priority task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Update documentation",
    "description": "Add API examples",
    "status": "PENDING",
    "priority": "LOW",
    "dueDate": "2026-02-20T23:59:59"
  }'

# Completed task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Setup development environment",
    "description": "Install all required tools",
    "status": "COMPLETED",
    "priority": "HIGH"
  }'
```

## Expected Responses

### Success Response (201 Created)
```json
{
  "success": true,
  "message": "Task created successfully",
  "data": {
    "id": 1,
    "title": "Complete Spring Boot Assignment",
    "description": "Build a RESTful Task Management API",
    "status": "IN_PROGRESS",
    "priority": "HIGH",
    "dueDate": "2026-02-20T23:59:59",
    "createdAt": "2026-02-13T04:30:00.123",
    "updatedAt": "2026-02-13T04:30:00.123",
    "completedAt": null
  },
  "timestamp": "2026-02-13T04:30:00.123"
}
```

### Validation Error Response (400 Bad Request)
```json
{
  "timestamp": "2026-02-13T04:30:00.123",
  "status": 400,
  "error": "Validation Failed",
  "message": "Invalid input data",
  "path": "/api/tasks",
  "validationErrors": {
    "title": "Title must be between 3 and 100 characters"
  }
}
```

### Not Found Response (404 Not Found)
```json
{
  "timestamp": "2026-02-13T04:30:00.123",
  "status": 404,
  "error": "Not Found",
  "message": "Task not found with id: 999",
  "path": "/api/tasks/999",
  "validationErrors": null
}
```

## Performance Testing

### Load Test with Multiple Requests
```bash
# Create 10 tasks in parallel
for i in {1..10}; do
  curl -X POST http://localhost:8080/api/tasks \
    -H "Content-Type: application/json" \
    -d "{\"title\": \"Task $i\", \"priority\": \"MEDIUM\"}" &
done
wait

# Verify all tasks were created
curl -X GET http://localhost:8080/api/tasks/statistics
```

---

**Note**: Replace `localhost:8080` with your actual server address if deployed elsewhere.
