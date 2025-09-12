package com.example.todolist;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

public class Task {
    private Long id;
    private String title;
    private boolean completed;
    
    // Assegura que Jackson pugui parsejar la data en format "yyyy-MM-dd"
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate lDate;

    // Constructor sense arguments (necessari per @RequestBody -> Jackson)
    public Task() {
        this.completed = false;
    }

    // Constructor bàsic (id + title)
    public Task(Long id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    // Constructor que necessites: id, title, dueDate
    public Task(Long id, String title, LocalDate limitDate) {
        this.id = id;
        this.title = title;
        this.completed = false;
        this.lDate = limitDate;
    }

    // Getters i setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public LocalDate getlDate() { return lDate; }
    public void setlDate(LocalDate lDate) { this.lDate = lDate; }

    @Override
    public String toString() {
        return "Task{" +
               "id=" + id +
               ", title='" + title + '\'' +
               ", completed=" + completed +
               ", lDate=" + lDate +
               '}';
    }
}
