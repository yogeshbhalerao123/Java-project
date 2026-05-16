package com.yogesh.daos;

import java.util.List;

import com.yogesh.models.Employee;

public interface EmployeeDAO {

    String CONURL = "jdbc:postgresql://localhost:5432/Yogesh";
    String DRIVERCLASSNAME = "org.postgresql.Driver";
    String DBUSERNAME = "postgres";
    String DBPASSWORD = "Mdi@2026#";

    void createConnection();
    void addEmployee(Employee employee);
    Employee getEmployee(int empId);
    List<Employee> getAllEmployees();
    void updateEmployee(Employee employee);
    void deleteEmployee(int empId);
    void closeConnection();
}

