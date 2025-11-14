package com.example.springboot_hello;

public class CustomException extends RuntimeException {
    public CustomException(String message) {
        super(message);
    }
}
