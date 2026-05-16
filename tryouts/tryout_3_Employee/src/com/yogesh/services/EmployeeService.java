package com.yogesh.services;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

import com.yogesh.models.Employee;

public class EmployeeService {
    private Employee[] employees;

    public void createEmployees() {
        Scanner sc = new Scanner(System.in);
        employees = new Employee[5];
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");
            System.out.print("Number: ");
            int no = sc.nextInt();
            sc.nextLine(); // Clear buffer
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Salary: ");
            double sal = sc.nextDouble();
            employees[i] = new Employee(no, name, sal);
        }
    }

    public void printEmployees() {
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public void sortEmployeesOnEmpNo() {
        Arrays.sort(employees, Comparator.comparingInt(Employee::getEmpNo));
        System.out.println("\n--- Sorted by Employee Number ---");
    }

    public void sortEmployeesOnSalary() {
        Arrays.sort(employees, Comparator.comparingDouble(Employee::getSalary));
        System.out.println("\n--- Sorted by Salary ---");
    }
}