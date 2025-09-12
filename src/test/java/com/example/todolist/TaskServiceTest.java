package com.example.todolist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    
    private TaskService taskService;
    private TaskRepository taskRepository;
    
    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
        taskService = new TaskService(taskRepository);
    }
    
    @Test
    void testAddTask_Success() {
        // Given
        String title = "Comprar pa";
        LocalDate dueDate = LocalDate.now().plusDays(1);
        
        // When
        Task result = taskService.addTask(title, dueDate);
        
        // Then
        assertNotNull(result);
        assertEquals(title, result.getTitle());
        assertEquals(dueDate, result.getlDate());
        assertFalse(result.isCompleted());
        assertNotNull(result.getId());
    }
    
    @Test
    void testAddTask_EmptyTitle_ThrowsException() {
        // Given
        String emptyTitle = "";
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.addTask(emptyTitle, null)
        );
        
        assertEquals("El títol és obligatori", exception.getMessage());
    }
    
    @Test
    void testAddTask_DuplicateTitle_ThrowsException() {
        // Given
        String title = "Estudiar Java";
        taskService.addTask(title, null);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.addTask(title, null)
        );
        
        assertEquals("Ja existeix una tasca amb aquest títol", exception.getMessage());
    }
    
    @Test
    void testAddTask_PastDate_ThrowsException() {
        // Given
        String title = "Tasca amb data passada";
        LocalDate pastDate = LocalDate.now().minusDays(1);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.addTask(title, pastDate)
        );
        
        assertEquals("La data límit no pot ser anterior a avui", exception.getMessage());
    }
    
    @Test
    void testListTasks() {
        // Given
        taskService.addTask("Tasca 1", null);
        taskService.addTask("Tasca 2", LocalDate.now().plusDays(1));
        
        // When
        List<Task> tasks = taskService.listTasks();
        
        // Then
        assertEquals(2, tasks.size());
    }
    
    @Test
    void testListTasksByStatus_Completed() {
        // Given
        Task task1 = taskService.addTask("Tasca completada", null);
        taskService.addTask("Tasca pendent", null);
        taskService.markCompleted(task1.getId());
        
        // When
        List<Task> completedTasks = taskService.listTasksByStatus(true);
        List<Task> pendingTasks = taskService.listTasksByStatus(false);
        
        // Then
        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());
        assertFalse(pendingTasks.get(0).isCompleted());
    }
    
    @Test
    void testMarkCompleted_Success() {
        // Given
        Task task = taskService.addTask("Tasca per completar", null);
        
        // When
        Task completedTask = taskService.markCompleted(task.getId());
        
        // Then
        assertTrue(completedTask.isCompleted());
        assertEquals(task.getId(), completedTask.getId());
    }
    
    @Test
    void testMarkCompleted_TaskNotFound_ThrowsException() {
        // Given
        Long nonExistentId = 999L;
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> taskService.markCompleted(nonExistentId)
        );
        
        assertEquals("No s'ha trobat la tasca amb id " + nonExistentId, exception.getMessage());
    }
}