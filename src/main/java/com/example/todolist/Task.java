package com.example.todolist;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

// Classe que representa una tasca de la llista
// Està composta per ID, títol, si està completada i data límit opcional
public class Task {
    private Long id;
    private String title;
    private boolean completed;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    // Constructor buit, ja que Spring el necessita per fer de JSON a objectes Java.
    public Task() {
        this.completed = false;
    }

    // Constructor bàsic per crear una tasca amb ID i títol
    public Task(Long id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    // Constructor complet per crear una tasca amb totes les dades
    public Task(Long id, String title, LocalDate dueDate) { 
        this.id = id;
        this.title = title;
        this.completed = false;
        this.dueDate = dueDate;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    
    // Converteix la tasca en text per mostrar-la fàcilment
    @Override
    public String toString() {
        return "Task{" +
               "id=" + id +
               ", title='" + title + '\'' +
               ", completed=" + completed +
               ", dueDate=" + dueDate +
               '}';
    }
}