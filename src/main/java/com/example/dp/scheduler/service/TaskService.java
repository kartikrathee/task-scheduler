package com.example.dp.scheduler.service;

import com.example.dp.scheduler.exception.TaskNotFoundException;
import com.example.dp.scheduler.model.Task;
import com.example.dp.scheduler.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing tasks.
 * Provides methods to save tasks, retrieve all tasks, and calculate the maximum profit.
 */
@Service
@Transactional
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    private static final int MAX_RETRIES = 3;


    /**
     * Saves a task to the repository.
     *
     * @param task The task to be saved.
     * @return The saved task.
     */
    public Task saveTask(Task task) {
        int attempts = 0;
        while (attempts < MAX_RETRIES) {
            try {
                return taskRepository.save(task);
            } catch (OptimisticLockingFailureException e) {
                attempts++;
                if (attempts >= MAX_RETRIES) {
                    throw new RuntimeException("Task was updated or deleted by another transaction. Please try again.");
                }
            }
        }
        throw new RuntimeException("Task was updated or deleted by another transaction. Please try again.");
    }

    /**
     * Retrieves all tasks from the repository.
     *
     * @return A list of all tasks.
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Calculates the maximum profit from non-overlapping tasks using a dynamic programming approach.
     *
     * @return The maximum profit.
     */
    public int getMaxProfit() {
        List<Task> tasks = taskRepository.findAll();
        if (tasks.isEmpty()) {
            throw new TaskNotFoundException("No tasks available to calculate profit.");
        }
        tasks.sort((a, b) -> a.getEndTime() - b.getEndTime());

        int n = tasks.size();
        int[] dp = new int[n];
        dp[0] = tasks.get(0).getProfit();

        for (int i = 1; i < n; i++) {
            int includeProfit = tasks.get(i).getProfit();
            int l = binarySearch(tasks, i);
            if (l != -1) {
                includeProfit += dp[l];
            }
            dp[i] = Math.max(includeProfit, dp[i - 1]);
        }
        return dp[n - 1];
    }

    /**
     * Helper method to perform binary search and find the latest non-conflicting task.
     *
     * @param tasks The list of tasks sorted by end time.
     * @param index The index of the current task.
     * @return The index of the latest non-conflicting task, or -1 if none exists.
     */
    private int binarySearch(List<Task> tasks, int index) {
        int low = 0, high = index - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (tasks.get(mid).getEndTime() <= tasks.get(index).getStart()) {
                if (tasks.get(mid + 1).getEndTime() <= tasks.get(index).getStart()) {
                    low = mid + 1;
                } else {
                    return mid;
                }
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
