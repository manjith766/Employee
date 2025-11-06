package com.neoteric.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ErrorResponce> handleEmployeeNotFound(EmployeeNotFoundException ex, WebRequest req) {
        ErrorResponce err = new ErrorResponce(
                "EMPLOYEE_NOT_FOUND",
                ex.getMessage(),
                req.getDescription(false)
        );
        return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponce> handleGeneric(Exception ex, WebRequest req) {
        ErrorResponce err = new ErrorResponce(
                "INTERNAL_ERROR",
                ex.getMessage(),
                req.getDescription(false)
        );
        return new ResponseEntity<>(err, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
