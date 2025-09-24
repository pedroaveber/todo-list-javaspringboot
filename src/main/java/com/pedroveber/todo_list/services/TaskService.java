package com.pedroveber.todo_list.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pedroveber.todo_list.entities.Task;
import com.pedroveber.todo_list.exceptions.ResourceNotFoundException;
import com.pedroveber.todo_list.repositories.TaskRepository;

@Service
public class TaskService {
  
  @Autowired
  private TaskRepository taskRepository;

  public Task createTask(Task task) {
    return taskRepository.save(task);
  }

  public List<Task>getAllTasks() {
    return taskRepository.findAll();
  }

  public Task getTaskById(String taskId) {
    return taskRepository
      .findById(taskId)
      .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
  }

  public void deleteTask(String taskId) {
    Task task = taskRepository
      .findById(taskId)
      .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

    taskRepository.delete(task);
  }

  public Task updateTask(Task task) {
    Task taskToUpdate = taskRepository
      .findById(task.getId())
      .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

    taskToUpdate.setTitle(task.getTitle());
    taskToUpdate.setDescription(task.getDescription());
    taskToUpdate.setCompletedAt(task.getCompletedAt());

    return taskRepository.save(taskToUpdate);
  }
}
