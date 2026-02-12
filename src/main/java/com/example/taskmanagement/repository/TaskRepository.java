package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.Task.TaskPriority;
import com.example.taskmanagement.model.Task.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Task entity
 * Provides CRUD operations and custom queries
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Find tasks by status
     */
    List<Task> findByStatus(TaskStatus status);

    /**
     * Find tasks by priority
     */
    List<Task> findByPriority(TaskPriority priority);

    /**
     * Find tasks by status and priority
     */
    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);

    /**
     * Find tasks with due date before a specific date
     */
    List<Task> findByDueDateBefore(LocalDateTime date);

    /**
     * Find tasks with due date between two dates
     */
    List<Task> findByDueDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Find tasks by title containing a keyword (case-insensitive)
     */
    List<Task> findByTitleContainingIgnoreCase(String keyword);

    /**
     * Find overdue tasks (pending or in-progress with due date in the past)
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate < :currentDate AND t.status IN ('PENDING', 'IN_PROGRESS')")
    List<Task> findOverdueTasks(LocalDateTime currentDate);

    /**
     * Count tasks by status
     */
    long countByStatus(TaskStatus status);
}
