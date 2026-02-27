package com.todolist.mapper;

import com.todolist.dto.CreateTaskRequest;
import com.todolist.dto.PutTaskRequest;
import com.todolist.dto.TaskDTO;
import com.todolist.dto.UpdateTaskRequest;
import com.todolist.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public Task toEntity(CreateTaskRequest request) {
        return new Task(
                null,
                request.getTitle(),
                request.getDescription(),
                request.getStatus()
                );
    }

    public Task toEntity(PutTaskRequest request) {
        return new Task(null, request.getTitle(), request.getDescription(), request.getStatus());
    }

    public void update(PutTaskRequest request, Task task) {
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
    }

    public void update(UpdateTaskRequest request, Task task) {
        if (request.title() != null)
            task.setTitle(request.title());
        if (request.status() != null)
            task.setStatus(request.status());
        if (request.description() != null)
            task.setDescription(request.description());

    }

    public TaskDTO toDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getUser().getId()
        );
    }

}
