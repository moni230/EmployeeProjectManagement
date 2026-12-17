package org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler;

public class DetailsNotFoundException extends RuntimeException {
    public DetailsNotFoundException(String message){
        super(message);
    }
}