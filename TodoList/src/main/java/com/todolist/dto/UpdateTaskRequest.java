package com.todolist.dto;

import com.todolist.entity.Task;

public record UpdateTaskRequest(String title, String description, Task.Status status) { }
