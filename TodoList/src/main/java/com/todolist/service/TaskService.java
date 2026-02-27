package com.todolist.service;

import com.todolist.dto.CreateTaskRequest;
import com.todolist.dto.PutTaskRequest;
import com.todolist.dto.TaskDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TaskService {
    TaskDTO addTask(CreateTaskRequest request);

    void deleteTask(long id);

    TaskDTO findTaskById(long id);

    List<TaskDTO> findAll();
    Page<TaskDTO> findAll(Pageable pageable);

    TaskDTO updateTask(PutTaskRequest request, long id);

}
