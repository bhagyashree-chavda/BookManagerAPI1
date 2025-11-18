package com.example.BookManagerAPI.exception;

public class DuplicateIsbnException extends  RuntimeException {

    public DuplicateIsbnException(String message) {
        super(message);
    }
}
