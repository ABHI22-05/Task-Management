package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.TaskDTO;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.Task.TaskPriority;
import com.example.taskmanagement.model.Task.TaskStatus;
import com.example.taskmanagement.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service layer for Task business logic
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TaskService {

    private final TaskRepository taskRepository;

    /**
     * Get all tasks
     */
    public List<Task> getAllTasks() {
        log.info("Fetching all tasks");
        return taskRepository.findAll();
    }

    /**
     * Get task by ID
     */
    public Task getTaskById(Long id) {
        log.info("Fetching task with ID: {}", id);
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    /**
     * Create a new task
     */
    @Transactional
    public Task createTask(TaskDTO taskDTO) {
        log.info("Creating new task with title: {}", taskDTO.getTitle());

        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus() != null ? taskDTO.getStatus() : TaskStatus.PENDING);
        task.setPriority(taskDTO.getPriority() != null ? taskDTO.getPriority() : TaskPriority.MEDIUM);
        task.setDueDate(taskDTO.getDueDate());

        Task savedTask = taskRepository.save(task);
        log.info("Task created successfully with ID: {}", savedTask.getId());
        return savedTask;
    }

    /**
     * Update an existing task
     */
    @Transactional
    public Task updateTask(Long id, TaskDTO taskDTO) {
        log.info("Updating task with ID: {}", id);

        Task task = getTaskById(id);

        if (taskDTO.getTitle() != null) {
            task.setTitle(taskDTO.getTitle());
        }
        if (taskDTO.getDescription() != null) {
            task.setDescription(taskDTO.getDescription());
        }
        if (taskDTO.getStatus() != null) {
            task.setStatus(taskDTO.getStatus());
            // Set completed date when status changes to COMPLETED
            if (taskDTO.getStatus() == TaskStatus.COMPLETED && task.getCompletedAt() == null) {
                task.setCompletedAt(LocalDateTime.now());
            }
        }
        if (taskDTO.getPriority() != null) {
            task.setPriority(taskDTO.getPriority());
        }
        if (taskDTO.getDueDate() != null) {
            task.setDueDate(taskDTO.getDueDate());
        }

        Task updatedTask = taskRepository.save(task);
        log.info("Task updated successfully with ID: {}", updatedTask.getId());
        return updatedTask;
    }

    /**
     * Delete a task
     */
    @Transactional
    public void deleteTask(Long id) {
        log.info("Deleting task with ID: {}", id);
        Task task = getTaskById(id);
        taskRepository.delete(task);
        log.info("Task deleted successfully with ID: {}", id);
    }

    /**
     * Get tasks by status
     */
    public List<Task> getTasksByStatus(TaskStatus status) {
        log.info("Fetching tasks with status: {}", status);
        return taskRepository.findByStatus(status);
    }

    /**
     * Get tasks by priority
     */
    public List<Task> getTasksByPriority(TaskPriority priority) {
        log.info("Fetching tasks with priority: {}", priority);
        return taskRepository.findByPriority(priority);
    }

    /**
     * Search tasks by title
     */
    public List<Task> searchTasksByTitle(String keyword) {
        log.info("Searching tasks with keyword: {}", keyword);
        return taskRepository.findByTitleContainingIgnoreCase(keyword);
    }

    /**
     * Get overdue tasks
     */
    public List<Task> getOverdueTasks() {
        log.info("Fetching overdue tasks");
        return taskRepository.findOverdueTasks(LocalDateTime.now());
    }

    /**
     * Get task statistics
     */
    public TaskStatistics getTaskStatistics() {
        log.info("Calculating task statistics");

        long totalTasks = taskRepository.count();
        long pendingTasks = taskRepository.countByStatus(TaskStatus.PENDING);
        long inProgressTasks = taskRepository.countByStatus(TaskStatus.IN_PROGRESS);
        long completedTasks = taskRepository.countByStatus(TaskStatus.COMPLETED);
        long cancelledTasks = taskRepository.countByStatus(TaskStatus.CANCELLED);
        long overdueTasks = taskRepository.findOverdueTasks(LocalDateTime.now()).size();

        return new TaskStatistics(totalTasks, pendingTasks, inProgressTasks,
                completedTasks, cancelledTasks, overdueTasks);
    }

    /**
     * Inner class for task statistics
     */
    public record TaskStatistics(
            long totalTasks,
            long pendingTasks,
            long inProgressTasks,
            long completedTasks,
            long cancelledTasks,
            long overdueTasks) {
    }
}
