package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.TaskDTO;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.Task.TaskPriority;
import com.example.taskmanagement.model.Task.TaskStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for TaskController
 * Tests the full stack including controller, service, and repository layers
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TaskControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private TaskDTO validTaskDTO;

    @BeforeEach
    void setUp() {
        validTaskDTO = new TaskDTO();
        validTaskDTO.setTitle("Integration Test Task");
        validTaskDTO.setDescription("This is a test task");
        validTaskDTO.setStatus(TaskStatus.PENDING);
        validTaskDTO.setPriority(TaskPriority.HIGH);
    }

    @Test
    void createTask_WithValidData_ShouldReturn201() throws Exception {
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Task created successfully"))
                .andExpect(jsonPath("$.data.title").value("Integration Test Task"))
                .andExpect(jsonPath("$.data.status").value("PENDING"))
                .andExpect(jsonPath("$.data.priority").value("HIGH"))
                .andExpect(jsonPath("$.data.id").exists())
                .andExpect(jsonPath("$.data.createdAt").exists());
    }

    @Test
    void createTask_WithInvalidData_ShouldReturn400() throws Exception {
        TaskDTO invalidDTO = new TaskDTO();
        invalidDTO.setTitle("AB"); // Too short (min 3 characters)

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Validation Failed"))
                .andExpect(jsonPath("$.validationErrors").exists());
    }

    @Test
    void createTask_WithBlankTitle_ShouldReturn400() throws Exception {
        TaskDTO invalidDTO = new TaskDTO();
        invalidDTO.setTitle("");
        invalidDTO.setDescription("Valid description");

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors.title").exists());
    }

    @Test
    void getAllTasks_ShouldReturnTaskList() throws Exception {
        // Create a task first
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)));

        // Get all tasks
        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    void getTaskById_WhenExists_ShouldReturnTask() throws Exception {
        // Create a task
        String response = mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)))
                .andReturn().getResponse().getContentAsString();

        // Extract ID from response
        Long taskId = objectMapper.readTree(response).get("data").get("id").asLong();

        // Get task by ID
        mockMvc.perform(get("/api/tasks/" + taskId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(taskId))
                .andExpect(jsonPath("$.data.title").value("Integration Test Task"));
    }

    @Test
    void getTaskById_WhenNotExists_ShouldReturn404() throws Exception {
        mockMvc.perform(get("/api/tasks/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value(containsString("Task not found")));
    }

    @Test
    void updateTask_WithValidData_ShouldReturn200() throws Exception {
        // Create a task
        String response = mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)))
                .andReturn().getResponse().getContentAsString();

        Long taskId = objectMapper.readTree(response).get("data").get("id").asLong();

        // Update task
        TaskDTO updateDTO = new TaskDTO();
        updateDTO.setTitle("Updated Task Title");
        updateDTO.setStatus(TaskStatus.COMPLETED);

        mockMvc.perform(put("/api/tasks/" + taskId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.title").value("Updated Task Title"))
                .andExpect(jsonPath("$.data.status").value("COMPLETED"))
                .andExpect(jsonPath("$.data.completedAt").exists());
    }

    @Test
    void deleteTask_WhenExists_ShouldReturn200() throws Exception {
        // Create a task
        String response = mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)))
                .andReturn().getResponse().getContentAsString();

        Long taskId = objectMapper.readTree(response).get("data").get("id").asLong();

        // Delete task
        mockMvc.perform(delete("/api/tasks/" + taskId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Task deleted successfully"));

        // Verify task is deleted
        mockMvc.perform(get("/api/tasks/" + taskId))
                .andExpect(status().isNotFound());
    }

    @Test
    void getTasksByStatus_ShouldReturnFilteredTasks() throws Exception {
        // Create tasks with different statuses
        validTaskDTO.setStatus(TaskStatus.PENDING);
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)));

        validTaskDTO.setTitle("Another Task");
        validTaskDTO.setStatus(TaskStatus.COMPLETED);
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)));

        // Get pending tasks
        mockMvc.perform(get("/api/tasks/status/PENDING"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[*].status", everyItem(is("PENDING"))));
    }

    @Test
    void getTasksByPriority_ShouldReturnFilteredTasks() throws Exception {
        // Create task with HIGH priority
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)));

        // Get high priority tasks
        mockMvc.perform(get("/api/tasks/priority/HIGH"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[*].priority", everyItem(is("HIGH"))));
    }

    @Test
    void searchTasks_ShouldReturnMatchingTasks() throws Exception {
        // Create task
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)));

        // Search for tasks
        mockMvc.perform(get("/api/tasks/search")
                .param("keyword", "Integration"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[*].title",
                        everyItem(containsStringIgnoringCase("Integration"))));
    }

    @Test
    void getStatistics_ShouldReturnCorrectCounts() throws Exception {
        // Create multiple tasks
        validTaskDTO.setStatus(TaskStatus.PENDING);
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)));

        validTaskDTO.setTitle("Completed Task");
        validTaskDTO.setStatus(TaskStatus.COMPLETED);
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(validTaskDTO)));

        // Get statistics
        mockMvc.perform(get("/api/tasks/statistics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.totalTasks").value(greaterThanOrEqualTo(2)))
                .andExpect(jsonPath("$.data.pendingTasks").exists())
                .andExpect(jsonPath("$.data.completedTasks").exists());
    }
}
