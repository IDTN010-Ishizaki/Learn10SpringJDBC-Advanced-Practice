package com.example.demo.exception;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.ApiError;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class MovieReviewHandler {

    @ExceptionHandler({ MovieNotFoundException.class })
    public ResponseEntity<ApiError> handleNotFound(RuntimeException ex, HttpServletRequest request) {
        ApiError error = ApiError.notFound(request.getRequestURI(), ex.getMessage());
        return ResponseEntity.status(error.getStatus()).body(error);
    }

    @ExceptionHandler()
    public ResponseEntity<ApiError> handleBadRequest(RuntimeException ex, HttpServletRequest request) {
        ApiError error = ApiError.badRequest(request.getRequestURI(), ex.getMessage(), List.of());
        return ResponseEntity.status(error.getStatus()).body(error);
    }

    @ExceptionHandler({ MethodArgumentNotValidException.class })
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<String> details = ex
                .getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .toList();

        ApiError error = ApiError.badRequest(request.getRequestURI(), "入力値が不正です", details);
        return ResponseEntity.status(error.getStatus()).body(error);
    }

    @ExceptionHandler({ DataAccessException.class })
    public ResponseEntity<ApiError> handleDataAccess(DataAccessException ex, HttpServletRequest request) {
        ApiError error = ApiError.internalError(request.getRequestURI(), ex.getMessage());

        return ResponseEntity.badRequest().body(error);
    }
}
