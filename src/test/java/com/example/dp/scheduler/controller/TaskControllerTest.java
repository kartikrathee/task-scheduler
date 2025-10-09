package com.example.dp.scheduler.controller;

import com.example.dp.scheduler.model.Task;
import com.example.dp.scheduler.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Unit test class for TaskController.
 * Tests the endpoints using MockMvc and Mockito.
 */
@WebMvcTest(TaskController.class)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    /**
     * Tests the createTask endpoint for successfully creating a task.
     */
    @Test
    public void testCreateTask() throws Exception {
        Task task = new Task(1L, "Sample Task", 0, 5, 50);
        when(taskService.saveTask(Mockito.any(Task.class))).thenReturn(task);

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"name\":\"Sample Task\",\"start\":0,\"end\":5,\"profit\":50}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(task.getId()))
                .andExpect(jsonPath("$.name").value(task.getName()))
                .andExpect(jsonPath("$.profit").value(task.getProfit()));
    }

    /**
     * Tests the getAllTasks endpoint for retrieving all tasks.
     */
    @Test
    public void testGetAllTasks() throws Exception {
        Task task1 = new Task(1L, "Task 1", 0, 6, 50);
        Task task2 = new Task(2L, "Task 2", 3, 8, 70);
        when(taskService.getAllTasks()).thenReturn(Arrays.asList(task1, task2));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(task1.getId()))
                .andExpect(jsonPath("$[1].id").value(task2.getId()));
    }

    /**
     * Tests the getMaxProfit endpoint for calculating maximum profit.
     */
    @Test
    public void testGetMaxProfit() throws Exception {
        when(taskService.getMaxProfit()).thenReturn(100);

        mockMvc.perform(get("/tasks/max-profit"))
                .andExpect(status().isOk())
                .andExpect(content().string("100"));
    }
}
