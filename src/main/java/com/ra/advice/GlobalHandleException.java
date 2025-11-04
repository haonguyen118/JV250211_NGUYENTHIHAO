package com.ra.advice;

import com.ra.exception.HttpConfict;
import com.ra.exception.HttpNotFound;
import com.ra.models.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandleException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String,String> errors = new HashMap<>();
        e.getFieldErrors().forEach((error-> {
            errors.put(error.getField(), error.getDefaultMessage());
        }));
        return new ResponseEntity<>(
                ApiResponse.builder()
                        .success(false)
                        .message(e.getMessage())
                        .data(errors)
                        .httpStatus(HttpStatus.BAD_REQUEST.value())
                        .build()
                , HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpConfict.class)
    public ResponseEntity<?> handleHttpConfict(HttpConfict e) {
        return new ResponseEntity<>(
                ApiResponse.builder()
                        .success(false)
                        .message(e.getMessage())
                        .data("Conflict")
                        .httpStatus(HttpStatus.CONFLICT.value())
                        .build(),HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(HttpNotFound.class)
    public ResponseEntity<?> handleHttpNotFound(HttpNotFound e) {
        return new ResponseEntity<>(
                ApiResponse.builder()
                        .success(false)
                        .message(e.getMessage())
                        .data("Not found")
                        .httpStatus(HttpStatus.NOT_FOUND.value())
                        .build(),HttpStatus.NOT_FOUND
        );
    }
}
