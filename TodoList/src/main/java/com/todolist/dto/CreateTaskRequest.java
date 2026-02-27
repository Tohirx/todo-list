package com.todolist.dto;

import com.todolist.entity.Task;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class CreateTaskRequest {
    @NotBlank(message = "Title must not be blank")
    @NotNull(message = "Title is required")
    private String title;
    @NotBlank(message = "Description must not be blank")
    private String description;
    @NotNull(message = "Status must not be null")
    private Task.Status status;

    public CreateTaskRequest() {}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Task.Status getStatus() {
        return status;
    }

    public void setStatus(Task.Status status) {
        this.status = status;
    }
}
