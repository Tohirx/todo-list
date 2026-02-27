package com.todolist.exception;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(String message){};
    public TaskNotFoundException(String message, long id){};
    public TaskNotFoundException(long id){
        super("Could not find task with id " + id);
    };
}
