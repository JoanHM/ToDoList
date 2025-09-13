package com.example.todolist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//Testos unitaris per la classe TaskService
class TaskServiceTest {
    
    private TaskService taskService;
    private TaskRepository taskRepository;
    
    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
        taskService = new TaskService(taskRepository);
    }
    
    // Test per verificar que es crea una tasca correctament amb totes les seves dades
    @Test
    void testCreateTask_Success() {  
        // Given
        String title = "Comprar pa";
        LocalDate dueDate = LocalDate.now().plusDays(1);
        
        // When
        Task result = taskService.createTask(title, dueDate);
        
        // Then
        assertNotNull(result);
        assertEquals(title, result.getTitle());
        assertEquals(dueDate, result.getDueDate());
        assertFalse(result.isCompleted());
        assertNotNull(result.getId());
    }
    
    // Test que verifica que salti una excepció quan el títol està buit
    @Test
    void testCreateTask_EmptyTitle_ThrowsException() {
        // Given
        String emptyTitle = "";
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.createTask(emptyTitle, null) 
        );
        
        assertEquals("El títol és obligatori", exception.getMessage()); 
    }
    
    // Test que verifica que no es poden crear dues tasques amb el mateix títol
    @Test
    void testCreateTask_DuplicateTitle_ThrowsException() {  
        // Given
        String title = "Estudiar Java";
        taskService.createTask(title, null); 
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.createTask(title, null)  
        );
        
        assertEquals("Ja existeix una tasca amb aquest títol", exception.getMessage());
    }
    
    // Test que verifica que no es poden crear tasques amb data límit passada
    @Test
    void testCreateTask_PastDate_ThrowsException() { 
        // Given
        String title = "Tasca amb data passada";
        LocalDate pastDate = LocalDate.now().minusDays(1);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.createTask(title, pastDate)
        );
        
        assertEquals("La data límit no pot ser anterior a avui", exception.getMessage());
    }
    
    // Test que verifica que estorinin totes les tasques creades
    @Test
    void testListTasks() {
        // Given
        taskService.createTask("Tasca 1", null);  
        taskService.createTask("Tasca 2", LocalDate.now().plusDays(1));
        
        // When
        List<Task> tasks = taskService.listTasks();
        
        // Then
        assertEquals(2, tasks.size());
    }
    
    // Test per filtrar tasques per estat
    @Test
    void testListTasksByStatus_Completed() {
        // Given
        Task task1 = taskService.createTask("Tasca completada", null);
        taskService.createTask("Tasca pendent", null);
        taskService.completeTask(task1.getId());
        
        // When
        List<Task> completedTasks = taskService.listTasksByStatus(true);
        List<Task> pendingTasks = taskService.listTasksByStatus(false);
        
        // Then
        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());
        assertFalse(pendingTasks.get(0).isCompleted());
    }
    
    // Test per verificar que una tasca es marca com a completada
    @Test
    void testCompleteTask_Success() { 
        // Given
        Task task = taskService.createTask("Tasca per completar", null); 
        
        // When
        Task completedTask = taskService.completeTask(task.getId());
        
        // Then
        assertTrue(completedTask.isCompleted());
        assertEquals(task.getId(), completedTask.getId());
    }
    
    // Test per verificar que salta excepció quan s'intenta completar una tasca inexistent
    @Test
    void testCompleteTask_TaskNotFound_ThrowsException() {
        // Given
        Long nonExistentId = 999L;
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.completeTask(nonExistentId)
        );
        
        assertEquals("No s'ha trobat la tasca amb id " + nonExistentId, exception.getMessage());
    }
}