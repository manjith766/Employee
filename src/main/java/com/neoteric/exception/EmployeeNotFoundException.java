package com.neoteric.exception;

public class EmployeeNotFoundException extends RuntimeException{
    public EmployeeNotFoundException(Long id){
        super("Employee Not Found: " + id+"not found");
    }
}
