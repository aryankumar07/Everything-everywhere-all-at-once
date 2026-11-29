package com.example.paitent_service.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionhandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        HashMap<String, String> errors = new HashMap<String, String>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors);

    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleEmailNotFound(EmailAlreadyExistsException ex) {
        HashMap<String, String> errors = new HashMap<String, String>();

        log.warn("Email Already present : {}" , ex.getMessage());
        errors.put("message" , "Email Already present register with a new email");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlePatientNorFound(PatientNotFoundException ex) {
        HashMap<String, String> errors = new HashMap<String, String>();

        log.warn("Patient Not Found : {}" , ex.getMessage());
        errors.put("message" , "Patient not found");

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGlobalException(Exception ex) {
        HashMap<String, String> errors = new HashMap<String, String>();

        errors.put("Global Exception", ex.getMessage());

        return ResponseEntity.badRequest().body(errors);

    }


}
