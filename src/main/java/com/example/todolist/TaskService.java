package com.example.todolist;

import java.util.List;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Task addTask(String title, LocalDate lDate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("El títol és obligatori");
        }
        
        boolean exists = repo.findAll().stream()
            .anyMatch(task -> task.getTitle().equalsIgnoreCase(title));
        if (exists) {
            throw new IllegalArgumentException("Ja existeix una tasca amb aquest títol");
        }

        if (lDate != null && lDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La data límit no pot ser anterior a avui");
        }
        
        return repo.addTask(title, lDate);
    }

    public List<Task> listTasks() {
        return repo.findAll();
    }

    public List<Task> listTasksByStatus(boolean completed) {
        return repo.findAll().stream()
            .filter(task -> task.isCompleted() == completed)
            .collect(Collectors.toList());
    }
    
    public Task markCompleted(Long id) {
        Task task = repo.findById(id);
        if (task == null) {
            throw new IllegalArgumentException("No s'ha trobat la tasca amb id " + id);
        }
        task.setCompleted(true);
        return task;
    }
}