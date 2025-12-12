package com.ct.service;

import com.ct.domain.Task;
import com.ct.repository.TaskRepository;

import java.util.List;

public class TaskService {
    private final TaskRepository taskRepo;

    public TaskService(TaskRepository taskRepo) {
        this.taskRepo = taskRepo;
    }

    public void assignTask(Task t) throws Exception {
        taskRepo.insert(t);
    }

    public List<Task> getUserTasks(int userId) throws Exception {
        return taskRepo.findByUser(userId);
    }

    public void removeTask(int taskId) throws Exception {
        taskRepo.delete(taskId);
    }
}
