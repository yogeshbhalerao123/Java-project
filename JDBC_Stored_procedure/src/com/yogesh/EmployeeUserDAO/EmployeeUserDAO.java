package com.yogesh.EmployeeUserDAO;

import java.sql.Connection;
import java.util.List;

import com.yogesh.models.Employee;
import com.yogesh.models.User;

public interface EmployeeUserDAO {
	String URL = "jdbc:postgresql://localhost:5432/Yogesh";
	String USER = "postgres";
	String PASS = "Mdi@2026#";

	// Method Signatures
	Connection createConnection();
	void closeConnection(Connection con);

	List<Employee> getEmployees();
	List<User> getUsers();
}
