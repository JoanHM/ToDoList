package com.example.todolist;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Test
    void testCreateTask() throws Exception {
        // Given
        Task expectedTask = new Task(1L, "Nova tasca", LocalDate.of(2025, 12, 31));
        when(taskService.addTask(anyString(), any(LocalDate.class))).thenReturn(expectedTask);

        // When & Then
        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Nova tasca\",\"lDate\":\"2025-12-31\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Nova tasca"))
                .andExpect(jsonPath("$.completed").value(false))
                .andExpect(jsonPath("$.lDate").value("2025-12-31"));
    }

    @Test
    void testGetAllTasks() throws Exception {
        // Given
        List<Task> tasks = Arrays.asList(
                new Task(1L, "Tasca 1", null),
                new Task(2L, "Tasca 2", LocalDate.of(2025, 12, 25))
        );
        when(taskService.listTasks()).thenReturn(tasks);

        // When & Then
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Tasca 1"))
                .andExpect(jsonPath("$[1].title").value("Tasca 2"));
    }

    @Test
    void testCompleteTask() throws Exception {
        // Given
        Task completedTask = new Task(1L, "Tasca a completar", null);
        completedTask.setCompleted(true);
        when(taskService.markCompleted(1L)).thenReturn(completedTask);

        // When & Then
        mockMvc.perform(put("/tasks/1/complete"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.completed").value(true));
    }
}