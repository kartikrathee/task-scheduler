package com.example.dp.scheduler.exception;

/**
 * Custom exception to handle scenarios where a task is invalid.
 * Extends RuntimeException to provide unchecked exception functionality.
 */
public class InvalidTaskException extends RuntimeException {

    /**
     * Constructs a new InvalidTaskException with the specified detail message.
     *
     * @param message The detail message explaining the reason for the exception.
     */
    public InvalidTaskException(String message) {
        super(message);
    }
}
