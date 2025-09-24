package com.pedroveber.todo_list.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pedroveber.todo_list.communications.CreateTaskRequest;
import com.pedroveber.todo_list.communications.CreateTaskResponse;
import com.pedroveber.todo_list.communications.UpdateTaskRequest;
import com.pedroveber.todo_list.entities.Task;
import com.pedroveber.todo_list.services.TaskService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/tasks")
public class TaskController {
  
  @Autowired
  private TaskService taskService;

  @GetMapping
  public ResponseEntity<List<Task>> getAllTasks() {
    return new ResponseEntity<>(taskService.getAllTasks(), HttpStatus.OK);
  }

  @GetMapping("/{taskId}")
  public ResponseEntity<Task> getTaskById(@PathVariable String taskId) {
    return new ResponseEntity<>(taskService.getTaskById(taskId), HttpStatus.OK);
  }

  @PostMapping()
  public ResponseEntity<CreateTaskResponse> createTask(@Valid @RequestBody CreateTaskRequest body) {
    Task task = taskService.createTask(
      new Task(body.getTitle(), 
      body.getDescription())
    );

    return new ResponseEntity<>(new CreateTaskResponse(task.getId()), HttpStatus.CREATED);
  }

  @PutMapping("/{taskId}")
  public void updateTaskById(@PathVariable String taskId, @RequestBody UpdateTaskRequest body) {
    Task task = taskService.getTaskById(taskId);
    
    task.setTitle(body.getTitle());
    task.setDescription(body.getDescription());

    taskService.updateTask(task);
  }

  @PatchMapping("/{taskId}/complete")
  public void completeTask(@PathVariable String taskId) {
    Task task = taskService.getTaskById(taskId);
    task.setCompletedAt(LocalDateTime.now());
    taskService.updateTask(task);
  }

  @DeleteMapping("/{taskId}")
  public void deleteTaskById(@PathVariable String taskId) {
    Task task = taskService.getTaskById(taskId);
    taskService.deleteTask(task.getId());
  }

}
