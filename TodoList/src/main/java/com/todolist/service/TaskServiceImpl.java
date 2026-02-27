package com.todolist.service;

import com.todolist.dto.CreateTaskRequest;
import com.todolist.dto.PutTaskRequest;
import com.todolist.dto.TaskDTO;
import com.todolist.entity.Task;
import com.todolist.exception.TaskNotFoundException;
import com.todolist.mapper.TaskMapper;
import com.todolist.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper mapper;


    public TaskServiceImpl(TaskRepository taskRepository, TaskMapper mapper) {
        this.taskRepository = taskRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public TaskDTO addTask(CreateTaskRequest request) {
        Task savedTask =  taskRepository.save(mapper.toEntity(request));

        return mapper.toDTO(savedTask);
    }

    @Override
    @Transactional
    public void deleteTask(long id) {

        Optional<Task> result = taskRepository.findById(id);

        if (result.isEmpty())
            throw new TaskNotFoundException(id);

        taskRepository.deleteById(id);
    }

    @Override
    public TaskDTO findTaskById(long id) {
        Optional<Task> result = taskRepository.findById(id);

        if (result.isEmpty())
            throw new TaskNotFoundException(id);

        return mapper.toDTO(result.get());
    }

    @Override
    public List<TaskDTO> findAll() {

        return taskRepository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    public Page<TaskDTO> findAll(Pageable pageable) {
        return taskRepository.findAll(pageable).map(mapper::toDTO);
    }

    @Override
    public TaskDTO updateTask(PutTaskRequest request, long id) {

        Optional<Task> result = taskRepository.findById(id);

        if (result.isEmpty()) {
            Task savedTask = taskRepository.save(mapper.toEntity(request));

            return mapper.toDTO(savedTask);
        } else {
            Task task = result.get();

            mapper.update(request, task);

            Task updatedTask = taskRepository.save(task);

            return mapper.toDTO(updatedTask);

        }


    }
}
