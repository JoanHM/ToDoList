package com.example.todolist;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return service.addTask(task.getTitle(), task.getlDate());
    }

    @GetMapping
    public List<Task> getAllTasks() {
    	
        return service.listTasks();
    }
    
    @GetMapping("/completed")
    public List<Task> getCompletedTasks() {
        return service.listTasksByStatus(true);
    }

    @GetMapping("/pending")
    public List<Task> getPendingTasks() {
        return service.listTasksByStatus(false);
    }

    @PutMapping("/{id}/complete")
    public Task completeTask(@PathVariable Long id) {
        return service.markCompleted(id);
    }
}