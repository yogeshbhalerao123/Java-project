package com.yogesh.model;


public class Student {

    private int rollNo;
    private String firstName;
    private String lastName;
    private double percent;

    public Student() {
        rollNo = 1;
        firstName = "N/A";
        lastName = "N/A";
        percent = 0;
    }

    public Student(int rollNo, String firstName, String lastName, double percent) {
        this.rollNo = rollNo;
        this.firstName = firstName;
        this.lastName = lastName;
        this.percent = percent;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getPercent() {
        return percent;
    }

    public void setPercent(double percent) {
        this.percent = percent;
    }
}