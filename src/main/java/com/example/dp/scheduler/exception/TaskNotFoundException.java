package com.example.dp.scheduler.exception;

/**
 * Custom exception to handle scenarios where a task is not found.
 * Extends RuntimeException to provide unchecked exception functionality.
 */
public class TaskNotFoundException extends RuntimeException {

    /**
     * Constructs a new TaskNotFoundException with the specified detail message.
     *
     * @param message The detail message explaining the reason for the exception.
     */
    public TaskNotFoundException(String message) {
        super(message);
    }
}
