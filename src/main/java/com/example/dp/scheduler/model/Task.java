package com.example.dp.scheduler.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Entity class representing a task.
 * This class maps to the "TASK" table in the database.
 * Provides fields for task ID, name, start time, end time, profit, and version (for optimistic locking).
 */
@Entity
@Table(name = "TASK")
@Data
public class Task {

    /**
     * The unique identifier for the task.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The name or description of the task.
     */
    private String name;

    /**
     * The start time of the task.
     */
    private int start;

    /**
     * The end time of the task.
     */
    private int endTime;

    /**
     * The profit associated with completing the task.
     */
    private int profit;

    /**
     * The version number for optimistic locking.
     */
    @Version
    private Integer version;

    /**
     * Default constructor for Task.
     * Initializes the version field to 0.
     */
    public Task() {
        this.version = 0; // Initialize version
    }

    /**
     * Parameterized constructor for Task.
     *
     * @param id      The unique identifier for the task.
     * @param name    The name or description of the task.
     * @param start   The start time of the task.
     * @param endTime The end time of the task.
     * @param profit  The profit associated with completing the task.
     */
    public Task(Long id, String name, int start, int endTime, int profit) {
        this.id = id;
        this.name = name;
        this.start = start;
        this.endTime = endTime;
        this.profit = profit;
        this.version = 0; // Initialize version
    }
}
