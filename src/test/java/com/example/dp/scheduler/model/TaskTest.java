package com.example.dp.scheduler.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit test class for the Task model.
 * Validates the behavior of the Task class.
 */
public class TaskTest {

    /**
     * Tests the default constructor and initialization of fields.
     */
    @Test
    public void testDefaultConstructor() {
        Task task = new Task();
        assertNotNull(task, "Task object should not be null.");
        assertEquals(0, task.getVersion(), "Default version should be initialized to 0.");
    }

    /**
     * Tests the parameterized constructor for correctly setting field values.
     */
    @Test
    public void testParameterizedConstructor() {
        Long id = 1L;
        String name = "Sample Task";
        int start = 0;
        int endTime = 5;
        int profit = 100;

        Task task = new Task(id, name, start, endTime, profit);

        assertEquals(id, task.getId(), "Task ID should match the provided value.");
        assertEquals(name, task.getName(), "Task name should match the provided value.");
        assertEquals(start, task.getStart(), "Task start time should match the provided value.");
        assertEquals(endTime, task.getEndTime(), "Task end time should match the provided value.");
        assertEquals(profit, task.getProfit(), "Task profit should match the provided value.");
        assertEquals(0, task.getVersion(), "Default version should be initialized to 0.");
    }

    /**
     * Tests the setter methods for updating field values.
     */
    @Test
    public void testSettersAndGetters() {
        Task task = new Task();
        task.setId(1L);
        task.setName("Test Task");
        task.setStart(2);
        task.setEndTime(6);
        task.setProfit(150);

        assertEquals(1L, task.getId(), "Task ID should be set correctly.");
        assertEquals("Test Task", task.getName(), "Task name should be set correctly.");
        assertEquals(2, task.getStart(), "Task start time should be set correctly.");
        assertEquals(6, task.getEndTime(), "Task end time should be set correctly.");
        assertEquals(150, task.getProfit(), "Task profit should be set correctly.");
    }
}
