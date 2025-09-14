package com.jessicaraposo.sendemail.web;

import com.jessicaraposo.sendemail.service.exception.ApiError;
import com.jessicaraposo.sendemail.service.exception.InvalidIntegrationException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
        List<String> details = ex.getBindingResult().getFieldErrors()
                .stream().map(FieldError::getDefaultMessage).toList();

        ApiError body = new ApiError();
        body.setTimestamp(Instant.now());
        body.setStatus(HttpStatus.BAD_REQUEST.value());
        body.setError("Validation error");
        body.setDetails(details);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraint(ConstraintViolationException ex) {
        List<String> details = ex.getConstraintViolations()
                .stream().map(v -> v.getPropertyPath() + ": " + v.getMessage()).toList();

        ApiError body = new ApiError();
        body.setTimestamp(Instant.now());
        body.setStatus(HttpStatus.BAD_REQUEST.value());
        body.setError("Constraint violation");
        body.setDetails(details);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(InvalidIntegrationException.class)
    public ResponseEntity<ApiError> handleIntegration(InvalidIntegrationException ex) {
        ApiError body = new ApiError();
        body.setTimestamp(Instant.now());
        body.setStatus(HttpStatus.BAD_REQUEST.value());
        body.setError("Invalid configuration");
        body.setDetails(List.of(ex.getMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex) {
        ApiError body = new ApiError();
        body.setTimestamp(Instant.now());
        body.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.setError("Internal error");
        body.setDetails(List.of(ex.getMessage()));

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
