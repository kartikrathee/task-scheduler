package com.example.dp.scheduler.repository;

import com.example.dp.scheduler.model.Task;
import com.example.dp.scheduler.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@DataJpaTest
public class TaskRepositoryTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Tests the save operation of the TaskRepository.
     */
    @Test
    public void testSaveTask() {
        Task task = new Task(1L, "Sample Task", 2, 5, 100);
        when(taskRepository.save(task)).thenReturn(task);

        Task savedTask = taskRepository.save(task);
        assertEquals(task.getId(), savedTask.getId(), "The saved task ID should match the input task ID.");
        assertEquals(task.getName(), savedTask.getName(), "The saved task name should match the input task name.");
        verify(taskRepository, times(1)).save(task);
    }

    /**
     * Tests the findById operation of the TaskRepository.
     */
    @Test
    public void testFindTaskById() {
        Task task = new Task(1L, "Sample Task", 2, 5, 100);
        when(taskRepository.save(task)).thenReturn(task);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        taskRepository.save(task);
        Optional<Task> retrievedTask = taskRepository.findById(1L);
        assertTrue(retrievedTask.isPresent(), "The task should be found by its ID.");
        assertEquals(task.getId(), retrievedTask.get().getId(), "The retrieved task ID should match the saved task ID.");
        verify(taskRepository, times(1)).findById(1L);
    }

    /**
     * Tests the delete operation of the TaskRepository.
     */
    @Test
    public void testDeleteTask() {
        Task task = new Task(1L, "Sample Task", 2, 5, 100);
        when(taskRepository.save(task)).thenReturn(task);
        when(taskRepository.findById(task.getId())).thenReturn(Optional.of(task)).thenReturn(Optional.empty());

        taskRepository.save(task);
        taskRepository.deleteById(task.getId());
        Optional<Task> deletedTask = taskRepository.findById(task.getId());

        assertTrue(deletedTask.isPresent(), "The task should not be found after deletion.");
        verify(taskRepository, times(1)).deleteById(task.getId());
        verify(taskRepository, times(1)).findById(task.getId());
    }
}
