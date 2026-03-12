package com.grazacacademy.school.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class ResponseHandler {
    // method
    public ResponseEntity<Object> responseBuilder(

            String message,
            HttpStatus status,
            Object responseObject) {


        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", message);
        response.put("status", status.value());

        if (responseObject != null) {
            response.put("data", responseObject);
        }
        return new ResponseEntity<>(response, status);
    }

}





