package com.example.todolist;

import java.util.*;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;

//Repositori que s'encarrega de emmagatzema les tasques, utilitzant HashMap com la "base de dades" en memòria
@Repository
public class TaskRepository {
    private Map<Long, Task> tasks = new HashMap<>();
    private Long nextTaskId = 1L;

    // Crea i guarda una nova tasca, assignant-li un ID únic automàtic
    public Task createTask(String title, LocalDate dueDate) {
        Task task = new Task(nextTaskId++, title, dueDate);
        tasks.put(task.getId(), task);
        return task;
    }
    
    // Obté totes les tasques guardades
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    // Cerca una tasca concreta mitjançant l'ID
    public Task findById(Long id) {
        return tasks.get(id);
    }
    
    // Verifica si existeix una tasca amb el títol especificat, ignorant majúscules i minúscules
    public boolean existsByTitleIgnoreCase(String title) {
        return tasks.values().stream()
            .anyMatch(task -> task.getTitle().equalsIgnoreCase(title));
    }
}