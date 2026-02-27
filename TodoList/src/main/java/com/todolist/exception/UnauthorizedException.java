package com.todolist.exception;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException() {super("Username or password incorrect");}
}
