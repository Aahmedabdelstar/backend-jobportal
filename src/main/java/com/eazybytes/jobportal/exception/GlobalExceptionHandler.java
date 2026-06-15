package com.eazybytes.jobportal.exception;

import com.eazybytes.jobportal.dto.ErrorResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static org.springframework.web.servlet.function.RequestPredicates.path;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    // validation failures -> 400 + one message per field
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidation(
        MethodArgumentNotValidException ex, WebRequest request
    ){
        Map<String,String> fieldErrors = new HashMap<>();
        for (FieldError fieldError: ex.getBindingResult().getFieldErrors()){
            fieldErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        String path = path(request);
        log.warn("Validation field for {} : {}", path, fieldErrors);

        return ResponseEntity.badRequest().body(new ErrorResponseDto(
                path, HttpStatus.BAD_REQUEST.value(),
                "Validation failed", LocalDateTime.now(), fieldErrors));

    }

    // broken JSON in the body -> 400
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDto> handleUnreadable(
            HttpMessageNotReadableException ex, WebRequest request) {

        String path = path(request);
        log.warn("Malformed request body for {} : {}", path, ex.getMessage());

        return ResponseEntity.badRequest().body(new ErrorResponseDto(
                path, HttpStatus.BAD_REQUEST.value(),
                "Malformed JSON request body", LocalDateTime.now(), null));
    }

    // DB constraint violations that slip past validation -> 409
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleDataIntegrity(
            DataIntegrityViolationException ex, WebRequest request) {

        String path = path(request);
        log.error("Data integrity violation for {}", path, ex);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponseDto(
                path, HttpStatus.CONFLICT.value(),
                "Data integrity violation: " + ex.getMostSpecificCause().getMessage(),
                LocalDateTime.now(), null));
    }

    // anything else -> 500, stack trace goes to the log only
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGeneric(Exception ex, WebRequest request) {
        String path = path(request);
        log.error("Unexpected error for {}", path, ex);

        return ResponseEntity.internalServerError().body(new ErrorResponseDto(
                path, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred", LocalDateTime.now(), null));
    }

    private String path(WebRequest request) {
        return ((ServletWebRequest) request).getRequest().getRequestURI();
    }
}
