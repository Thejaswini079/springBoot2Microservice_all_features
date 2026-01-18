package com.customer.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<Map<String,String>> handleCustomerExists(CustomerAlreadyExistsException ex){
        Map<String,String> res = new HashMap<>();
        res.put("error" , "Customer Exists");
        res.put("message" , ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(res);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String,String> handleCustomerNotFound(CustomerNotFoundException ex){
        Map<String,String> res = new HashMap<>();
        res.put("error" , "Customer Not Found");
        res.put("message" , ex.getMessage());
        return res;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String,String> handleException(Exception ex){
        Map<String,String> res = new HashMap<>();
        res.put("error" , "Internal Server Error");
        res.put("message" , ex.getMessage());
        return res;
    }
}
