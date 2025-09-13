package com.example.todolist;

import java.util.List;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.stream.Collectors;

//Servei que conté tota la lògica
//Aquí es validen les dades, les regles i es coordina amb el repositori
@Service
public class TaskService {
    private final TaskRepository taskRepository;  
    
    // Constructor que rep el repositori
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Crea una nova tasca amb validacions comprovant que el títol no estigui buit ni repetit
    // També revisa que la data no sigui en passat
    public Task createTask(String title, LocalDate dueDate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("El títol és obligatori");
        }
        
        if (taskRepository.existsByTitleIgnoreCase(title)) {
            throw new IllegalArgumentException("Ja existeix una tasca amb aquest títol");
        }

        if (dueDate != null && dueDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La data límit no pot ser anterior a avui");
        }
        
        return taskRepository.createTask(title, dueDate);
    }
    // Obté totes les tasques del sistema
    public List<Task> listTasks() {
        return taskRepository.findAll();
    }

    // Obté les tasques filtrades pel seu estat
    public List<Task> listTasksByStatus(boolean completed) {
        return taskRepository.findAll().stream()
            .filter(task -> task.isCompleted() == completed)
            .collect(Collectors.toList());
    }
    
    // Marca la tasca com a completada
    public Task completeTask(Long id) {  
        Task task = taskRepository.findById(id);
        if (task == null) {
            throw new IllegalArgumentException("No s'ha trobat la tasca amb id " + id);
        }
        task.setCompleted(true);
        return task;
    }
}