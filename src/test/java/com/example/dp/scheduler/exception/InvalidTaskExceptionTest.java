package com.example.dp.scheduler.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit test class for InvalidTaskException.
 * Verifies the behavior and functionality of the custom exception.
 */
public class InvalidTaskExceptionTest {

    /**
     * Tests the creation and message retrieval of InvalidTaskException.
     */
    @Test
    public void testInvalidTaskExceptionMessage() {
        String errorMessage = "Invalid task details provided.";

        // Create an InvalidTaskException with a specific message
        InvalidTaskException exception = new InvalidTaskException(errorMessage);

        // Assert that the exception message is correctly set
        assertEquals(errorMessage, exception.getMessage(),
                "The exception message should match the provided error message.");
    }

    /**
     * Tests the exception throwing mechanism of InvalidTaskException.
     */
    @Test
    public void testInvalidTaskExceptionThrowing() {
        String errorMessage = "This task is not valid.";

        // Assert that the exception is thrown with the correct message
        Exception exception = assertThrows(InvalidTaskException.class, () -> {
            throw new InvalidTaskException(errorMessage);
        });

        assertEquals(errorMessage, exception.getMessage(),
                "The exception message should match when thrown.");
    }
}
