package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.ApiResponse;
import com.example.taskmanagement.dto.TaskDTO;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.Task.TaskPriority;
import com.example.taskmanagement.model.Task.TaskStatus;
import com.example.taskmanagement.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Task Management API
 * Provides endpoints for CRUD operations and task queries
 */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    /**
     * GET /api/tasks - Get all tasks
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<Task>>> getAllTasks() {
        log.info("GET /api/tasks - Fetching all tasks");
        List<Task> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(
                ApiResponse.success("Tasks retrieved successfully", tasks));
    }

    /**
     * GET /api/tasks/{id} - Get task by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Task>> getTaskById(@PathVariable Long id) {
        log.info("GET /api/tasks/{} - Fetching task by ID", id);
        Task task = taskService.getTaskById(id);
        return ResponseEntity.ok(
                ApiResponse.success("Task retrieved successfully", task));
    }

    /**
     * POST /api/tasks - Create a new task
     */
    @PostMapping
    public ResponseEntity<ApiResponse<Task>> createTask(@Valid @RequestBody TaskDTO taskDTO) {
        log.info("POST /api/tasks - Creating new task");
        Task createdTask = taskService.createTask(taskDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success("Task created successfully", createdTask));
    }

    /**
     * PUT /api/tasks/{id} - Update an existing task
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Task>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskDTO taskDTO) {
        log.info("PUT /api/tasks/{} - Updating task", id);
        Task updatedTask = taskService.updateTask(id, taskDTO);
        return ResponseEntity.ok(
                ApiResponse.success("Task updated successfully", updatedTask));
    }

    /**
     * DELETE /api/tasks/{id} - Delete a task
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id) {
        log.info("DELETE /api/tasks/{} - Deleting task", id);
        taskService.deleteTask(id);
        return ResponseEntity.ok(
                ApiResponse.success("Task deleted successfully", null));
    }

    /**
     * GET /api/tasks/status/{status} - Get tasks by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<Task>>> getTasksByStatus(@PathVariable TaskStatus status) {
        log.info("GET /api/tasks/status/{} - Fetching tasks by status", status);
        List<Task> tasks = taskService.getTasksByStatus(status);
        return ResponseEntity.ok(
                ApiResponse.success("Tasks retrieved successfully", tasks));
    }

    /**
     * GET /api/tasks/priority/{priority} - Get tasks by priority
     */
    @GetMapping("/priority/{priority}")
    public ResponseEntity<ApiResponse<List<Task>>> getTasksByPriority(@PathVariable TaskPriority priority) {
        log.info("GET /api/tasks/priority/{} - Fetching tasks by priority", priority);
        List<Task> tasks = taskService.getTasksByPriority(priority);
        return ResponseEntity.ok(
                ApiResponse.success("Tasks retrieved successfully", tasks));
    }

    /**
     * GET /api/tasks/search?keyword={keyword} - Search tasks by title
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Task>>> searchTasks(@RequestParam String keyword) {
        log.info("GET /api/tasks/search?keyword={} - Searching tasks", keyword);
        List<Task> tasks = taskService.searchTasksByTitle(keyword);
        return ResponseEntity.ok(
                ApiResponse.success("Search completed successfully", tasks));
    }

    /**
     * GET /api/tasks/overdue - Get overdue tasks
     */
    @GetMapping("/overdue")
    public ResponseEntity<ApiResponse<List<Task>>> getOverdueTasks() {
        log.info("GET /api/tasks/overdue - Fetching overdue tasks");
        List<Task> tasks = taskService.getOverdueTasks();
        return ResponseEntity.ok(
                ApiResponse.success("Overdue tasks retrieved successfully", tasks));
    }

    /**
     * GET /api/tasks/statistics - Get task statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<ApiResponse<TaskService.TaskStatistics>> getStatistics() {
        log.info("GET /api/tasks/statistics - Fetching task statistics");
        TaskService.TaskStatistics stats = taskService.getTaskStatistics();
        return ResponseEntity.ok(
                ApiResponse.success("Statistics retrieved successfully", stats));
    }
}
