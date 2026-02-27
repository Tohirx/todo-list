package com.todolist.mapper;

import com.todolist.dto.CreateUserRequest;
import com.todolist.dto.UpdateUserRequest;
import com.todolist.dto.UserDTO;
import com.todolist.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getUsername(),
                user.getEmail()
        );
    }

    public User toEntity(CreateUserRequest request) {
        return new User(
                null,
                request.getFirstName(),
                request.getLastName(),
                request.getUsername(),
                request.getEmail(),
                null,
                null
        );
    }

    public void update(UpdateUserRequest request, User user) {

        if (request.getFirstName() != null)
            user.setFirstName(request.getFirstName());
        if (request.getLastName() != null)
            user.setLastName(request.getLastName());
        if (request.getEmail() != null)
            user.setEmail(request.getEmail());
    }
}
