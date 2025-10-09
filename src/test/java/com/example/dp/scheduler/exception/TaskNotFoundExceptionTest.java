package com.example.dp.scheduler.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit test class for TaskNotFoundException.
 * Verifies the behavior and functionality of the custom exception.
 */
public class TaskNotFoundExceptionTest {

    /**
     * Tests the creation and message retrieval of TaskNotFoundException.
     */
    @Test
    public void testTaskNotFoundExceptionMessage() {
        String errorMessage = "Task not found.";

        // Create a TaskNotFoundException with a specific message
        TaskNotFoundException exception = new TaskNotFoundException(errorMessage);

        // Assert that the exception message is correctly set
        assertEquals(errorMessage, exception.getMessage(),
                "The exception message should match the provided error message.");
    }

    /**
     * Tests the exception throwing mechanism of TaskNotFoundException.
     */
    @Test
    public void testTaskNotFoundExceptionThrowing() {
        String errorMessage = "Task with given ID not found.";

        // Assert that the exception is thrown with the correct message
        Exception exception = assertThrows(TaskNotFoundException.class, () -> {
            throw new TaskNotFoundException(errorMessage);
        });

        assertEquals(errorMessage, exception.getMessage(),
                "The exception message should match when thrown.");
    }
}
