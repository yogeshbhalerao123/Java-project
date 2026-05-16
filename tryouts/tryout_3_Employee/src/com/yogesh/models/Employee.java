package com.yogesh.models;


public class Employee {
    private int empNo;
    private String empName;
    private double salary;

    // Parameterized constructor
    public Employee(int empNo, String empName, double salary) {
        this.empNo = empNo;
        this.empName = empName;
        this.salary = salary;
    }

    // Getters and Setters
    public int getEmpNo() { return empNo; }
    public String getEmpName() { return empName; }
    public double getSalary() { return salary; }
    
    @Override
    public String toString() {
        return "ID: " + empNo + " | Name: " + empName + " | Salary: Rs." + salary;
    }
}
