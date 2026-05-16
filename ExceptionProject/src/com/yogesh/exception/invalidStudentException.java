package com.yogesh.exception;

public class invalidStudentException extends Exception {
    private String message;

    public invalidStudentException(String message) {
        super();
        this.message = message;
    }

    @Override
    public String toString() {
        return "InvalidStudentException [message=" + message + "]";
    }
}