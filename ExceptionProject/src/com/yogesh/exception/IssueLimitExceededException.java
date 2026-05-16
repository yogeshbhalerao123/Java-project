package com.yogesh.exception;


public class IssueLimitExceededException extends Exception {
    private String message;

    public IssueLimitExceededException(String message) {
        super();
        this.message = message;
    }

    @Override
    public String toString() {
        return "InvalidStudentException [message=" + message + "]";
    }
}