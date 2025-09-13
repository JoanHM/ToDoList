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

// Tests per comprovar que els endpoint HTTP funcionen correctament
@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

	@MockBean
    private TaskService taskService;

	// Test que simula enviar un JSON i verifica que la resposta sigui correcte
    @Test
    void testCreateTask() throws Exception {
        // Given
        Task expectedTask = new Task(1L, "Nova tasca", LocalDate.of(2025, 12, 31));
        when(taskService.createTask(anyString(), any(LocalDate.class))).thenReturn(expectedTask);

        // When & Then
        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Nova tasca\",\"dueDate\":\"2025-12-31\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Nova tasca"))
                .andExpect(jsonPath("$.completed").value(false))
                .andExpect(jsonPath("$.dueDate").value("2025-12-31"));
    }

    // Test que simula les tasques en el sistema i verifica que es tornin correctament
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

    // Test que simula les tasques completades en el sistema i verifica que només aquestes es tornin
    @Test
    void testGetCompletedTasks() throws Exception {
        // GIVEN
        Task completedTask1 = new Task(1L, "Tasca completada 1", null);
        completedTask1.setCompleted(true); 
        
        Task completedTask2 = new Task(3L, "Tasca completada 2", LocalDate.of(2025, 12, 20));
        completedTask2.setCompleted(true); 
        
        List<Task> completedTasks = Arrays.asList(completedTask1, completedTask2);
        
        when(taskService.listTasksByStatus(true)).thenReturn(completedTasks);

        // WHEN & THEN
        mockMvc.perform(get("/tasks/completed")) 
                .andExpect(status().isOk()) 
                .andExpect(jsonPath("$.length()").value(2)) 
                .andExpect(jsonPath("$[0].title").value("Tasca completada 1")) 
                .andExpect(jsonPath("$[0].completed").value(true))  
                .andExpect(jsonPath("$[1].title").value("Tasca completada 2")) 
                .andExpect(jsonPath("$[1].completed").value(true));  
    }

    // Test que simula que hi ha tasques pendents en el sistema i verifica que només aquestes es tornin
    @Test
    void testGetPendingTasks() throws Exception {
        // GIVEN
        Task pendingTask1 = new Task(2L, "Tasca pendent 1", LocalDate.of(2025, 11, 15));
        
        Task pendingTask2 = new Task(4L, "Tasca pendent 2", null);
        
        List<Task> pendingTasks = Arrays.asList(pendingTask1, pendingTask2);
        
        when(taskService.listTasksByStatus(false)).thenReturn(pendingTasks);

        // WHEN & THEN
        mockMvc.perform(get("/tasks/pending"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Tasca pendent 1"))
                .andExpect(jsonPath("$[0].completed").value(false))
                .andExpect(jsonPath("$[1].title").value("Tasca pendent 2"))
                .andExpect(jsonPath("$[1].completed").value(false));
    }
    
    // Test que simula una tasca especifica i verifica que es marqui com a completada
    @Test
    void testCompleteTask() throws Exception {
        // Given
        Task completedTask = new Task(1L, "Tasca a completar", null);
        completedTask.setCompleted(true);
        when(taskService.completeTask(1L)).thenReturn(completedTask);
        
        // When & Then
        mockMvc.perform(put("/tasks/1/complete"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.completed").value(true));
    }
}