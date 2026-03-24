package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Task;

public interface TaskService {
    Task createTask(Task task);
    List<Task> getAllTasks();
    Task completeTask(Long id);
}