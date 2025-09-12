package com.example.todolist;

import java.util.*;

import org.springframework.stereotype.Repository;
import java.time.LocalDate;


@Repository
public class TaskRepository {
    private Map<Long, Task> tasks = new HashMap<>();
    private Long counter = 1L;

    public Task addTask(String title, LocalDate lDate) {
        Task task = new Task(counter++, title, lDate);
        tasks.put(task.getId(), task);
        return task;
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Task findById(Long id) {
        return tasks.get(id);
    }
}