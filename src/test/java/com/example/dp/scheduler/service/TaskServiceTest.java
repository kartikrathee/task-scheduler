package com.example.dp.scheduler.service;

import com.example.dp.scheduler.exception.TaskNotFoundException;
import com.example.dp.scheduler.model.Task;
import com.example.dp.scheduler.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.OptimisticLockingFailureException;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@SpringBootTest
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Tests the saveTask method for successful task saving.
     */
    @Test
    public void testSaveTask() {
        Task task = new Task(1L, "Sample Task", 2, 5, 100);
        when(taskRepository.save(task)).thenReturn(task);

        Task savedTask = taskService.saveTask(task);
        assertEquals(task, savedTask, "The saved task should match the input task.");
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    public void testSaveTask_Exception() {
        Task task = new Task(1L, "Sample Task", 2, 5, 100);
        when(taskRepository.save(task)).thenThrow(OptimisticLockingFailureException.class);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            taskService.saveTask(task);
        });
        assertEquals("Task was updated or deleted by another transaction. Please try again.", exception.getMessage());
        verify(taskRepository, times(3)).save(task);
    }

    /**
     * Tests the getAllTasks method to ensure all tasks are retrieved successfully.
     */
    @Test
    public void testGetAllTasks() {
        Task task1 = new Task(1L, "Task 1", 0, 6, 50);
        Task task2 = new Task(2L, "Task 2", 2, 5, 60);
        when(taskRepository.findAll()).thenReturn(Arrays.asList(task1, task2));

        List<Task> tasks = taskService.getAllTasks();
        assertEquals(2, tasks.size(), "The task list should contain 2 tasks.");
        assertEquals(task1, tasks.get(0), "The first task should match task1.");
        assertEquals(task2, tasks.get(1), "The second task should match task2.");
        verify(taskRepository, times(1)).findAll();
    }

    /**
     * Tests the getMaxProfit method for calculating the maximum profit.
     */
    @Test
    public void testGetMaxProfit() {
        Task task1 = new Task(1L, "Task 1", 0, 6, 50);
        Task task2 = new Task(2L, "Task 2", 3, 8, 70);
        Task task3 = new Task(3L, "Task 3", 7, 9, 30);
        when(taskRepository.findAll()).thenReturn(Arrays.asList(task1, task2, task3));

        int maxProfit = taskService.getMaxProfit();
        assertEquals(80, maxProfit, "The maximum profit should be 80.");
        verify(taskRepository, times(1)).findAll();
    }

    /**
     * Tests the getMaxProfit method when no tasks are available.
     */
    @Test
    public void testGetMaxProfit_NoTasks() {
        when(taskRepository.findAll()).thenReturn(Arrays.asList());

        Exception exception = assertThrows(TaskNotFoundException.class, () -> {
            taskService.getMaxProfit();
        });
        assertEquals("No tasks available to calculate profit.", exception.getMessage());
        verify(taskRepository, times(1)).findAll();
    }
}
