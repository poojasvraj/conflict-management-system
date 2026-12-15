package com.fsd.conflict_system.exception;

import com.fsd.conflict_system.dto.ApiErrorResponse;
import com.fsd.conflict_system.dto.ConflictResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(
            ResourceNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiErrorResponse(
                        404,
                        "Not Found",
                        ex.getMessage(),
                        Instant.now(),
                        null
                )
        );
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ConflictResponse> handleConflict(
            ConflictException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ConflictResponse(
                        409,
                        ex.getMessage(),
                        ex.getRecordId(),
                        ex.getExpectedVersion(),
                        ex.getActualVersion(),
                        "Fetch the latest record and retry.",
                        Instant.now()
                )
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                )
        );

        return ResponseEntity.badRequest().body(
                new ApiErrorResponse(
                        400,
                        "Bad Request",
                        "Validation failed",
                        Instant.now(),
                        errors
                )
        );
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiErrorResponse> handleBadCredentials(
            BadCredentialsException ex) {

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new ApiErrorResponse(
                        401,
                        "Unauthorized",
                        "Invalid email or password",
                        Instant.now(),
                        null
                )
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleBadRequest(
            IllegalArgumentException ex) {

        return ResponseEntity.badRequest().body(
                new ApiErrorResponse(
                        400,
                        "Bad Request",
                        ex.getMessage(),
                        Instant.now(),
                        null
                )
        );
    }

    // Invalid JSON or an unknown enum value in the body
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> handleUnreadableBody(
            HttpMessageNotReadableException ex) {

        return ResponseEntity.badRequest().body(
                new ApiErrorResponse(
                        400,
                        "Bad Request",
                        "Request body is missing, malformed or has an invalid value",
                        Instant.now(),
                        null
                )
        );
    }

    // Logged in, but @PreAuthorize refused the role
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiErrorResponse> handleAccessDenied(
            AccessDeniedException ex) {

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                new ApiErrorResponse(
                        403,
                        "Forbidden",
                        "You do not have permission to do this",
                        Instant.now(),
                        null
                )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleOther(
            Exception ex) {

        // Spring's own web errors (404, 405, 415...) already know their status
        if (ex instanceof ErrorResponse error) {

            return ResponseEntity.status(error.getStatusCode())
                    .headers(error.getHeaders())
                    .body(new ApiErrorResponse(
                            error.getStatusCode().value(),
                            error.getBody().getTitle(),
                            error.getBody().getDetail(),
                            Instant.now(),
                            null
                    ));
        }

        log.error("Unexpected error", ex);

        return ResponseEntity.status(
                HttpStatus.INTERNAL_SERVER_ERROR
        ).body(
                new ApiErrorResponse(
                        500,
                        "Internal Server Error",
                        "An unexpected server error occurred",
                        Instant.now(),
                        null
                )
        );
    }
}