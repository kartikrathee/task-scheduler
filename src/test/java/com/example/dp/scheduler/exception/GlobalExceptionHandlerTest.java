package com.example.dp.scheduler.exception;

import org.junit.jupiter.api.Test;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

/**
 * Unit test class for GlobalExceptionHandler.
 * Contains tests for handling various exceptions and verifying the response.
 */
public class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

    /**
     * Tests the handling of TaskNotFoundException.
     */
    @Test
    public void testHandleTaskNotFoundException() {
        TaskNotFoundException ex = new TaskNotFoundException("Task not found.");
        ResponseEntity<String> response = exceptionHandler.handleTaskNotFoundException(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode(), "HTTP status should be NOT_FOUND.");
        assertEquals("Task not found.", response.getBody(), "Response body should match exception message.");
    }

    /**
     * Tests the handling of InvalidTaskException.
     */
    @Test
    public void testHandleInvalidTaskException() {
        InvalidTaskException ex = new InvalidTaskException("Invalid task details.");
        ResponseEntity<String> response = exceptionHandler.handleInvalidTaskException(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode(), "HTTP status should be BAD_REQUEST.");
        assertEquals("Invalid task details.", response.getBody(), "Response body should match exception message.");
    }

    /**
     * Tests the handling of OptimisticLockingFailureException.
     */
    @Test
    public void testHandleOptimisticLockingFailureException() {
        OptimisticLockingFailureException ex = mock(OptimisticLockingFailureException.class);
        ResponseEntity<String> response = exceptionHandler.handleOptimisticLockingFailureException(ex);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode(), "HTTP status should be CONFLICT.");
        assertEquals("Task was updated or deleted by another transaction. Please try again.", response.getBody(),
                "Response body should contain the appropriate error message.");
    }

    /**
     * Tests the handling of generic exceptions.
     */
    @Test
    public void testHandleGenericException() {
        Exception ex = new Exception("A generic error occurred.");
        ResponseEntity<String> response = exceptionHandler.handleGenericException(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode(), "HTTP status should be INTERNAL_SERVER_ERROR.");
        assertEquals("An unexpected error occurred: A generic error occurred.", response.getBody(),
                "Response body should contain the generic error message.");
    }
}
