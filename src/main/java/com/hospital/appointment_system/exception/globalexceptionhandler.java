package com.hospital.appointment_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class globalexceptionhandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(
            RuntimeException exception) {

        String message = exception.getMessage();

        HttpStatus status;

        if (message != null &&
                message.toLowerCase().contains("already booked")) {
            status = HttpStatus.CONFLICT;
        } else if (message != null &&
                (message.toLowerCase().contains("not found"))) {
            status = HttpStatus.NOT_FOUND;
        } else {
            status = HttpStatus.BAD_REQUEST;
        }

        Map<String, String> response = Map.of(
                "error", message == null ? "Request failed" : message,
                "status", status.toString()
        );

        return new ResponseEntity<>(response, status);
    }
}
