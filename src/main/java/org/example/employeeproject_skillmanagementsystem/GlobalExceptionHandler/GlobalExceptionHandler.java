package org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
    public class GlobalExceptionHandler {

        @ExceptionHandler(DetailsNotFoundException.class)
        public ResponseEntity<String> HandleGlobalException(DetailsNotFoundException ex){

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }
