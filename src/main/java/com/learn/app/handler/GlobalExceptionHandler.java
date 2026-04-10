package com.learn.app.handler;

import com.learn.app.exceptions.EmployeeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.net.ConnectException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<String> handleEmployeeNotFound(EmployeeNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(" Employee Not from Global exception" + ex.getMessage());
    }

    @ExceptionHandler(ConnectException.class)
    public ResponseEntity<String> handleZipkin(EmployeeNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("Employee Not from Global exception" + ex.getMessage());
    }
}
