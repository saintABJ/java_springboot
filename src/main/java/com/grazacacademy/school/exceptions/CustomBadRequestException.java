package com.grazacacademy.school.exceptions;

public class CustomBadRequestException extends RuntimeException {
    public  CustomBadRequestException(String message)
    {
        super(message);
    }
}
