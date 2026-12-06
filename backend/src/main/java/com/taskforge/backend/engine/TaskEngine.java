package com.taskforge.backend.engine;

import java.util.Map;
import java.util.UUID;

import com.taskforge.backend.Task;

public class TaskEngine {
    private Map<UUID, Task> tasks;

    public TaskEngine() {
        this.tasks = new HashMap<>();
    }

    void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        Task existingTask = tasks.putIfAbsent(task.getId(), task);
        if (existingTask != null) {
            throw new IllegalArgumentException("Task with this ID already exists");
        }
    }

/**
 * Removes a task from the engine by its ID.
 * @param taskId the ID of the task to remove
 *@return an Optional containing the removed task,
 * or an empty Optional if no task was found
 * @throws IllegalArgumentException if the task ID is null
 *
 * Time: O(1) average
 * Space: O(1) auxiliary
 */
    Optional<Task> removeTask(UUID taskId) {
        if (taskId == null) {
            throw new IllegalArgumentException("Task ID cannot be null");
        }
        return Optional.ofNullable(tasks.remove(taskId));
    }

/**
 * Retrieves a task from the engine using its ID.
 *
 * @param taskId the ID of the task to retrieve
 * @return an Optional containing the requested task,
 * or an empty Optional if no task was found
 * @throws IllegalArgumentException if the task ID is null
 *
 * Time: O(1) average
 * Space: O(1) auxiliary
 */

    Optional<Task> getTask(UUID taskId) {
        if (taskId == null) {
            throw new IllegalArgumentException("Task ID cannot be null");
        }

        return Optional.ofNullable(tasks.get(taskId));
    }

}
