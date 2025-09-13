package com.example.todolist;

import org.springframework.web.bind.annotation.*;
import java.util.*;

// Controlador REST que s'encarregarà de totes les peticions HTTP.
@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService; 

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Endpoint per crear una nova tasca
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task.getTitle(), task.getDueDate());
    }

    // Endpoint per obtenir totes les tasques
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.listTasks(); 
    }
    
    // Endpoint per obtenir només les tasques completades
    @GetMapping("/completed")
    public List<Task> getCompletedTasks() {
        return taskService.listTasksByStatus(true);
    }

    // Endpoint per obtenir només les tasques pendents
    @GetMapping("/pending")
    public List<Task> getPendingTasks() {
        return taskService.listTasksByStatus(false);
    }

    // Endpoint per marca una tasca com a completada 
    @PutMapping("/{id}/complete")
    public Task completeTask(@PathVariable Long id) {
        return taskService.completeTask(id);
    }
}