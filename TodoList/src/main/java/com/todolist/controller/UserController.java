package com.todolist.controller;

import com.todolist.dto.*;
import com.todolist.security.AuthUser;
import com.todolist.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/user/register")
    public ResponseEntity<UserDTO> registerUserRequest(@RequestBody @Valid RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(request));
    }


    @PostMapping("/user/tasks")
    public TaskDTO addTask(@RequestBody @Valid CreateTaskRequest request, @AuthenticationPrincipal AuthUser user) {
        return userService.addTaskForUser(request, user.getId());
    }

    @PatchMapping("user/edit")
    public ResponseEntity<UserDTO> updateUserDetail(@RequestBody UpdateUserRequest request,
                                                    @AuthenticationPrincipal AuthUser user) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(request, user.getId()));
    }


    // add functionality to change username
    @PatchMapping("user/edit/username")
    public ResponseEntity<UserDTO> changeUsername(@RequestBody UpdateUsernameRequest request, @AuthenticationPrincipal AuthUser user) {

        return ResponseEntity.status(HttpStatus.OK).body(userService.changeUsername(request, user.getId()));
    }

    @PatchMapping("/user/tasks/{taskId}")
    public ResponseEntity<TaskDTO> updateTaskRequest(@RequestBody UpdateTaskRequest request,
                                                     @AuthenticationPrincipal AuthUser user,
                                                     @PathVariable long taskId
                                                     ) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateTask(request, user.getId(), taskId));
    }
    
    // Add functionality for deleting accounts
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PostMapping("/user/account/delete")
    public void deleteAccount(@AuthenticationPrincipal AuthUser user, HttpSession httpSession) {
        userService.deleteUser(user.getId());
        httpSession.invalidate();

    }


    @GetMapping("/user/tasks")
    public Page<TaskDTO> getAllTasksForUser(@AuthenticationPrincipal AuthUser user, Pageable pageable) {
        return userService.getAllTasks(user.getId(), pageable);
    }

    @GetMapping("/user/task/{taskId}")
    public TaskDTO getTaskForUser(@AuthenticationPrincipal AuthUser user, @PathVariable Long taskId) {
        return userService.getTask(taskId, user.getId());
    }

    @DeleteMapping("/user/task/{taskId}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable long taskId, @AuthenticationPrincipal AuthUser user) {
        userService.deleteTask(taskId, user.getId());
    }

    @GetMapping("/user/me")
    public UserDTO currentLoggedInUser(@AuthenticationPrincipal AuthUser user) {
        return userService.findUserById(user.getId());
    }

    @PostMapping("/user/logout")
    public void logout(HttpSession httpSession) {
        httpSession.invalidate();
    }


}
