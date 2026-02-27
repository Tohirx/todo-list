package com.todolist.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {

        ApiError error = new ApiError(ex.getStatusCode().value(), ex.getFieldError().getDefaultMessage(), Instant.now());

        return ResponseEntity.badRequest().body(error);

    }

    @ExceptionHandler(UnauthorizedException.class)
    ResponseEntity<ApiError> handleUnauthorizedException(UnauthorizedException ex) {
       return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiError(
               HttpStatus.UNAUTHORIZED.value(),
               ex.getMessage(),
               Instant.now())
       );
    }

    @ExceptionHandler(UserConflictException.class)
    ResponseEntity<ApiError> handleUserConflictException(UserConflictException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiError(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                Instant.now())
        );
    }

    @ExceptionHandler(TaskNotFoundException.class)
    ResponseEntity<ApiError> taskNotFoundException(TaskNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                Instant.now())
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<ApiError> handleInvalidStatus(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest().body(
                new ApiError(
                        HttpStatus.BAD_REQUEST.value(),
                        "Invalid Status value. Expected one of [COMPLETED, IN_PROGRESS, PENDING]",
                        Instant.now()
                )
        );
    }

    @ExceptionHandler(UserNotFoundException.class)
    ResponseEntity<ApiError> userNotFoundException(UserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(
                        new ApiError(
                                HttpStatus.NOT_FOUND.value(),
                                ex.getMessage(),
                                Instant.now()
                        )
                );
    }




}
