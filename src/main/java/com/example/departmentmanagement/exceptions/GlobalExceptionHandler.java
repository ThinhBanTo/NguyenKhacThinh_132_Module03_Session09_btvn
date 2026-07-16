package com.example.departmentmanagement.exceptions;

import com.example.departmentmanagement.models.dtos.res.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleRuntimeException(ResourceNotFoundException ex) {
        return ResponseEntity.status(404).body(
                ApiResponse.builder()
                        .status("FAILED")
                        .message(ex.getMessage())
                        .build()
        );
    }
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<?> handleDuplicateException(DuplicateResourceException ex) {
        return ResponseEntity.status(409).body(
                ApiResponse.builder()
                        .status("FAILED")
                        .message(ex.getMessage())
                        .build()
        );
    }
    @ExceptionHandler(FileErrorException.class)
    public ResponseEntity<?> handleFileErrorException(FileErrorException ex) {
        return ResponseEntity.status(400).body(
                ApiResponse.builder()
                        .status("FAILED")
                        .message(ex.getMessage())
                        .build()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(
                (error) -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.status(400).body(
                ApiResponse.builder()
                .status("FAILED")
                .message("Validation Failed")
                .data(errors)
                .build()
        );
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {
        ex.printStackTrace();
        return ResponseEntity.status(500).body(
                ApiResponse.builder()
                .status("FAILED")
                .message("Internal Server Error")
                .build()
        );
    }
}
