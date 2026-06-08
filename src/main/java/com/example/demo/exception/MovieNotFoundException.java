package com.example.demo.exception;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(long id) {
        super("この映画は登録されていません。id=%d".formatted(id));
    }
}
