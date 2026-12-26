package com.pragma.personas.api.config;

import com.pragma.personas.model.exception.InvalidPersonException;
import com.pragma.personas.model.exception.PersonAlreadyExistsException;
import com.pragma.personas.model.exception.PersonNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String MESSAGE_KEY = "message";

    @ExceptionHandler(InvalidPersonException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleInvalid(InvalidPersonException ex) {
        return Map.of(MESSAGE_KEY, ex.getMessage());
    }


    @ExceptionHandler(PersonAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleAlreadyExists(PersonAlreadyExistsException ex) {
        return Map.of(MESSAGE_KEY, ex.getMessage());
    }


    @ExceptionHandler(PersonNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(PersonNotFoundException ex) {
        return Map.of(MESSAGE_KEY, ex.getMessage());
    }

}
