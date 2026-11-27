package org.example.employeeproject_skillmanagementsystem.GlobalExceptionHandler;


public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(String message){
        super(message);
    }
}
