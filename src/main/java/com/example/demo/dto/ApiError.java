package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiError {
    private LocalDateTime timestamp = LocalDateTime.now();
    private int status;
    private String reason;
    private String message;
    private String path;
    private List<String> details;

    public ApiError(HttpStatus status, String path, String message, List<String> details) {
        this.timestamp = LocalDateTime.now();
        this.status = status.value();
        this.reason = status.getReasonPhrase();
        this.message = message;
        this.path = path;
        this.details = details;
    }

    public static ApiError notFound(String path, String message) {
        return new ApiError(HttpStatus.NOT_FOUND, path, message, List.of());
    }

    public static ApiError badRequest(String path, String message, List<String> details) {
        return new ApiError(HttpStatus.BAD_REQUEST, path, message, details);
    }

    public static ApiError internalError(String path, String message) {
        return new ApiError(HttpStatus.INTERNAL_SERVER_ERROR, path, message, List.of());
    }
}