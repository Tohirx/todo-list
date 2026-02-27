package com.todolist.service;

import com.todolist.dto.*;
import com.todolist.entity.Task;
import com.todolist.entity.User;
import com.todolist.exception.TaskNotFoundException;
import com.todolist.exception.UnauthorizedException;
import com.todolist.exception.UserConflictException;
import com.todolist.exception.UserNotFoundException;
import com.todolist.mapper.TaskMapper;
import com.todolist.mapper.UserMapper;
import com.todolist.repository.TaskRepository;
import com.todolist.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final UserMapper mapper;
    private final TaskMapper taskMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper mapper, TaskMapper taskMapper, TaskRepository taskRepository) {
        this.userRepository = userRepository;
        this.mapper = mapper;
        this.taskMapper = taskMapper;
        this.taskRepository = taskRepository;
    }


    @Override
    public UserDTO findUserById(long id) {
        Optional<User> result = userRepository.findById(id);

        if (result.isEmpty())
            throw new UserNotFoundException(id);

        User user = result.get();

        return mapper.toDTO(user);

    }

    @Override
    public Page<UserDTO> findAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(mapper::toDTO);
    }

    @Override
    public UserDTO addUser(CreateUserRequest request) {
        User addedUser = userRepository.save(mapper.toEntity(request));

        return mapper.toDTO(addedUser);
    }

    @Override
    @Transactional
    public void deleteUser(long id) {
        Optional<User> result = userRepository.findById(id);

        if (result.isEmpty())
            throw new UserNotFoundException(id);

        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public UserDTO updateUser(UpdateUserRequest request, long id) {

        // id will always be valid because it is gotten from the current user session
        User user = userRepository.findById(id).get();
        mapper.update(request, user);

        User updatedUser = userRepository.save(user);

        return mapper.toDTO(updatedUser);

    }

    @Override
    @Transactional
    public TaskDTO addTaskForUser(CreateTaskRequest request, long userId) {
        Optional<User> result = userRepository.findById(userId);

        if (result.isEmpty())
            throw new UserNotFoundException(userId);

        User user = result.get();
        Task task = taskMapper.toEntity(request);

        task.setUser(user);

        return taskMapper.toDTO(taskRepository.save(task));

    }

    @Override
    @Transactional
    public UserDTO registerUser(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername()))
            throw new UserConflictException();

        User user = new User(
                null,
                request.getFirstName(),
                request.getLastName(),
                request.getUsername(),
                request.getEmail(),
                null,
                passwordEncoder().encode(request.getPassword())
        );

        User savedUser = userRepository.save(user);

        return mapper.toDTO(savedUser);
    }

    @Override
    public UserDTO loginUser(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername());

        if (user == null)
            throw new UnauthorizedException();

        if (!passwordEncoder().matches(request.getPassword(), user.getPassword()))
            throw new UnauthorizedException();


        return mapper.toDTO(user);

    }

    @Override
    @Transactional
    public void deleteTask(long taskId, long userId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId);
        if (task == null)
            throw new TaskNotFoundException(taskId);

        taskRepository.deleteById(taskId);
    }

    @Override
    public TaskDTO getTask(long taskId, long userId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId);

        if (task == null)
            throw new TaskNotFoundException(taskId);

        return taskMapper.toDTO(task);
    }

    @Override
    public Page<TaskDTO> getAllTasks(long userId, Pageable pageable) {
        return taskRepository.findByUserId(userId, pageable).map(taskMapper::toDTO);
    }

    @Override
    public TaskDTO updateTask(UpdateTaskRequest request, long userId, long taskId) {
        Task task = taskRepository.findByIdAndUserId(taskId, userId);

        if (task == null)
            throw new TaskNotFoundException(taskId);

        taskMapper.update(request, task);

        Task updatedTask = taskRepository.save(task);

        return taskMapper.toDTO(updatedTask);


    }

    @Override
    public UserDTO changeUsername(UpdateUsernameRequest request, Long id) {
        if (userRepository.existsByUsername(request.username()))
            throw new UserConflictException();

        // The id can't be invalid because it's gotten from the current logged-in user
        User user = userRepository.findById(id).get();
        user.setUsername(request.username());

        User savedUser = userRepository.save(user);

        return mapper.toDTO(savedUser) ;
    }

    @Bean
    private PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
