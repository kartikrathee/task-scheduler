package com.example.dp.scheduler.controller;

import com.example.dp.scheduler.model.Task;
import com.example.dp.scheduler.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller class to handle HTTP requests related to tasks.
 * Provides endpoints for creating tasks, retrieving all tasks, and calculating maximum profit.
 */
@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * Endpoint to create a new task.
     *
     * @param task The task object to be created.
     * @return The created task object.
     */
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.saveTask(task);
    }

    /**
     * Endpoint to retrieve all tasks.
     *
     * @return A list of all task objects.
     */
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    /**
     * Endpoint to calculate the maximum profit from non-overlapping tasks.
     *
     * @return The maximum profit as an integer.
     */
    @GetMapping("/max-profit")
    public int getMaxProfit() {
        return taskService.getMaxProfit();
    }
}
