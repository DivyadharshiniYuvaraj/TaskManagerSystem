package com.example.demo.service;

import com.example.demo.entity.Task;
import com.example.demo.exception.TaskNotFoundException;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.serviceImpl.TaskServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @InjectMocks
    private TaskServiceImpl taskService;

    @Mock
    private TaskRepository taskRepository;

    @Test
    void testCreateTask() {
        Task task = new Task(1L, "Test Task", "Desc", false);

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        Task saved = taskService.createTask(task);

        assertNotNull(saved);
        assertEquals("Test Task", saved.getTitle());
    }

    @Test
    void testGetAllTasks() {
        List<Task> tasks = List.of(
                new Task(1L, "Task1", "Desc1", false),
                new Task(2L, "Task2", "Desc2", false)
        );

        when(taskRepository.findAll()).thenReturn(tasks);

        List<Task> result = taskService.getAllTasks();

        assertEquals(2, result.size());
    }

    @Test
    void testCompleteTask_success() {
        Task task = new Task(1L, "Task", "Desc", false);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        Task updated = taskService.completeTask(1L);

        assertTrue(updated.isCompleted());
    }

    @Test
    void testCompleteTask_notFound() {
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(TaskNotFoundException.class, () -> {
            taskService.completeTask(1L);
        });

        assertEquals("Task not found with id: 1", exception.getMessage());
    }
}