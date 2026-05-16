package com.yogesh.model;

public class Student {

    private String studentId;
    private String studentName;
    private int booksAlreadyIssued;

    public Student() {
        super();
    }

    public Student(String studentId, String studentName, int booksAlreadyIssued) {
        super();
        this.studentId = studentId;
        this.studentName = studentName;
        this.booksAlreadyIssued = booksAlreadyIssued;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getBooksAlreadyIssued() {
        return booksAlreadyIssued;
    }

    public void setBooksAlreadyIssued(int booksAlreadyIssued) {
        this.booksAlreadyIssued = booksAlreadyIssued;
    }
}