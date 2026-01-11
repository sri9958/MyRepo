package com.example.yt.Exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException ex){

        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->errors.put(error.getField(),error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmailsAlreadyExistsException.class)
    public ResponseEntity<Map<String,String>> handleEmailsAlreadyExistsException(EmailsAlreadyExistsException ex){

        log.warn("Email address already exists {}",ex.getMessage());
        Map<String,String> errors = new HashMap<>();
        errors.put("message","Emails already exists");
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String,String>> handlePatientNotFoundException(PatientNotFoundException ex){
        log.warn("patient not found {} ",ex.getMessage());

        Map<String, String> errors = new HashMap<>();
         errors.put("message","Patient Not found");
         return ResponseEntity.badRequest().body(errors);
    }
}
