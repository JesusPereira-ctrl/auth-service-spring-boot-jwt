package com.app.authclient.exceptions;

import com.app.authclient.exceptions.custom.DuplicateValueException;
import com.app.authclient.exceptions.dto.ErrorRequestBodyResponse;
import com.app.authclient.exceptions.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.xml.bind.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorRequestBodyResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        return new ResponseEntity<>(
                new ErrorRequestBodyResponse(
                        "Missing fields or invalid request body",
                        ex.getFieldErrors().stream()
                                .map(fieldError -> fieldError.getField().concat(": ").concat(fieldError.getDefaultMessage()))
                                .toList(),
                        404,
                        request.getRequestURI(),
                        LocalDateTime.now()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(DuplicateValueException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateValueException(
            DuplicateValueException ex,
            HttpServletRequest request
    ) {
        return new ResponseEntity<>(
                new ErrorResponse(
                        ex.getMessage(),
                        400,
                        request.getRequestURI(),
                        LocalDateTime.now()
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler({ValidationException.class, BadCredentialsException.class, UsernameNotFoundException.class})
    public ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest request) {
        return new ResponseEntity<>(
                new ErrorResponse(
                        "Invalid credentials.",
                        401,
                        request.getRequestURI(),
                        LocalDateTime.now()
                ),
                HttpStatus.UNAUTHORIZED
        );
    }
}
