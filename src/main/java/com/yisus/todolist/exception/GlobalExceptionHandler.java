package com.yisus.todolist.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends RuntimeException {
  @ExceptionHandler(TaskNotFoundException.class)
  public ResponseEntity<String> handleNotFound(TaskNotFoundException ex) {
    return ResponseEntity.status(404).body(ex.getMessage());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();

    // Iteramos sobre cada error de campo
    ex.getBindingResult().getFieldErrors().forEach(error -> {
      // error.getField() → el nombre del campo
      // error.getDefaultMessage() → mensaje definido en @NotBlank, @Size...
      errors.put(error.getField(), error.getDefaultMessage());
    });

    // Devolvemos un 400 BAD REQUEST con JSON { "title": "mensaje", ... }
    return ResponseEntity.badRequest().body(errors);
  }

}
