package com.myapp.studentapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public HashMap<String, String> handleException(RuntimeException ex){
        HashMap<String, String> error=new HashMap<>();
        error.put("message", ex.getMessage());
        return error;
    }
}