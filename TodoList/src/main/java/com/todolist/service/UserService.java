package com.todolist.service;

import com.todolist.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserDTO findUserById(long id);
    Page<UserDTO> findAll(Pageable pageable);
    UserDTO addUser(CreateUserRequest request);
    void deleteUser(long id);
    UserDTO updateUser(UpdateUserRequest request, long id);
    TaskDTO addTaskForUser(CreateTaskRequest request, long id);
    UserDTO registerUser(RegisterRequest request);
    UserDTO loginUser(LoginRequest request);
    void deleteTask(long taskId, long userId);
    TaskDTO getTask(long taskId, long UserId);
    Page<TaskDTO> getAllTasks(long userId ,Pageable pageable);

    TaskDTO updateTask(UpdateTaskRequest request, long id, long taskId);
    UserDTO changeUsername(UpdateUsernameRequest request, Long id);
}
