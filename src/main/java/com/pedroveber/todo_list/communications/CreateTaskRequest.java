package com.pedroveber.todo_list.communications;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateTaskRequest {

  @NotBlank(message="Title is required")
  @Size(min=3, message="Title must be at least 3 characters long")
  private String title;

  private String description;

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }
}
