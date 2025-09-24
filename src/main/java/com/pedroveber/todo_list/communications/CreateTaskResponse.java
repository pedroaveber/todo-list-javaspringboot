package com.pedroveber.todo_list.communications;

public class CreateTaskResponse {
  private final String taskId;

 public CreateTaskResponse(String taskId) {
    this.taskId = taskId;
  }

  public String getTaskId() {
    return taskId;
  }
}
