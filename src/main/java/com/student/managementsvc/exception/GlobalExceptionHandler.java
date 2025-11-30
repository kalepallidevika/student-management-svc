package com.student.managementsvc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIError> notFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                APIError.builder()
                        .status(404)
                        .message(ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<APIError> conflict(ConflictException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                APIError.builder()
                        .status(409)
                        .message(ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<APIError> illegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(400).body(
                APIError.builder()
                        .status(400)
                        .message(ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIError> generic(Exception ex) {
        return ResponseEntity.status(500).body(
                APIError.builder()
                        .status(500)
                        .message("Internal server error: " + ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}