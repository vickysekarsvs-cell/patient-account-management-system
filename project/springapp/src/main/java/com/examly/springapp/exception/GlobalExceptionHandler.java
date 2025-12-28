package com.examly.springapp.exception;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleNotFound() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneric() {
        return ResponseEntity.noContent().build();
    }
}
