package com.todolist.exception;

public class ForbiddenException extends RuntimeException {
    public ForbiddenException() {super("You don't own this task");}
}
