package com.example.taskmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Task Management API
 * 
 * @author Student
 * @version 1.0
 */
@SpringBootApplication
public class TaskManagementApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagementApiApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("Task Management API is running!");
        System.out.println("API Base URL: http://localhost:8080/api/tasks");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("==============================================\n");
    }
}
