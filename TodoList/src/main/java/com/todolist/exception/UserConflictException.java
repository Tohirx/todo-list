package com.todolist.exception;

public class UserConflictException extends RuntimeException {
    public UserConflictException() {
        super("Username already exists");
    }
}
