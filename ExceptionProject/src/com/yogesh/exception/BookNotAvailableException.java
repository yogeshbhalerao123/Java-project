package com.yogesh.exception;

public class BookNotAvailableException extends Exception {
    private String message;

    public BookNotAvailableException(String message) {
        super();
        this.message = message;
    }

    @Override
    public String toString() {
        return "BookNotAvailableException [message=" + message + "]";
    }
}