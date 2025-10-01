package com.crio.rent_read.exception;


import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import com.crio.rent_read.dto.ApiError;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> notFound(ResourceNotFoundException ex) {
        ApiError err = ApiError.builder().message(ex.getMessage()).httpStatus(HttpStatus.NOT_FOUND.name()).localDateTime(LocalDateTime.now()).build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> badRequest(BadRequestException ex) {
        ApiError err = ApiError.builder().message(ex.getMessage()).httpStatus(HttpStatus.BAD_REQUEST.name()).localDateTime(LocalDateTime.now()).build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiError> accessDenied(AccessDeniedException ex) {
        ApiError err = ApiError.builder().message("Access Denied: You don't have permission to perform this action").httpStatus(HttpStatus.FORBIDDEN.name()).localDateTime(LocalDateTime.now()).build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(err);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> validation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream().findFirst().map(f -> f.getDefaultMessage()).orElse("Validation error");
        ApiError err = ApiError.builder().message(msg).httpStatus(HttpStatus.BAD_REQUEST.name()).localDateTime(LocalDateTime.now()).build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> all(Exception ex) {
        ApiError err = ApiError.builder().message(ex.getMessage()).httpStatus(HttpStatus.INTERNAL_SERVER_ERROR.name()).localDateTime(LocalDateTime.now()).build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
    }
}
