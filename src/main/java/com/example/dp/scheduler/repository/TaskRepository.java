package com.example.dp.scheduler.repository;

import com.example.dp.scheduler.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for managing Task entities.
 * Extends JpaRepository to provide CRUD operations and query method support.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {
}
