package com.grazacacademy.school.exceptions;

import com.grazacacademy.school.utils.ErrorHandler;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // instruct this method to capture all 400 bad request error
    @ExceptionHandler(CustomBadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorHandler handleBadRequestException(CustomBadRequestException exception) {
        return  new ErrorHandler(exception.getMessage(), HttpStatus.BAD_REQUEST.value(), System.currentTimeMillis());
    }

    @ExceptionHandler(ConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorHandler handleConflictException(ConflictException exception) {
        return  new ErrorHandler(exception.getMessage(), HttpStatus.CONFLICT.value(), System.currentTimeMillis());
    }

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorHandler handleEntityNotFoudException(EntityNotFoundException exception) {
        return  new ErrorHandler(exception.getMessage(), HttpStatus.NOT_FOUND.value(), System.currentTimeMillis());
    }

    // throw error one by one for best ux experience
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorHandler handleMethodException(MethodArgumentNotValidException exception) {
        String firstError = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                      //  error.getField() + " " +
                                error.getDefaultMessage())
                .findFirst()
                .orElse("Validation error occurred");
        return  new ErrorHandler(firstError, HttpStatus.BAD_REQUEST.value(), System.currentTimeMillis());
    }
}
