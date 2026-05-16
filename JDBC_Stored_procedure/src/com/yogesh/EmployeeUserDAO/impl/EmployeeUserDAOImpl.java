package com.yogesh.EmployeeUserDAO.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.yogesh.EmployeeUserDAO.EmployeeUserDAO;
import com.yogesh.models.Employee;
import com.yogesh.models.User;

public class EmployeeUserDAOImpl implements EmployeeUserDAO {

	@Override
	public Connection createConnection() {
		 try {
		        return DriverManager.getConnection(
		            EmployeeUserDAO.URL, 
		            EmployeeUserDAO.USER, 
		            EmployeeUserDAO.PASS
		        );
		    } catch (Exception e) {
		        throw new RuntimeException("DB Connection failed", e);
		    }
	}

	@Override
	public void closeConnection(Connection con) {
		try {
	        if (con != null) con.close();
	    } catch (Exception ignored) { 
	        // Connection closing exceptions are usually ignored
	    }
	}

	@Override
	public List<Employee> getEmployees() {
		List<Employee> employees = new ArrayList<>();
	    Connection con = null;

	    try {
	        con = createConnection();
	        
	        // Needed for transactions as PostgreSQL refcursors 
	        // only live inside a transaction
	        con.setAutoCommit(false);

	        CallableStatement cs = con.prepareCall("call getemployeesandusers(?, ?)");

	        // Registering the refcursor parameters
	        cs.registerOutParameter(1, Types.OTHER);
	        cs.registerOutParameter(2, Types.OTHER);

	        cs.execute();

	        // Retrieving the first refcursor as a ResultSet
	        ResultSet empRS = (ResultSet) cs.getObject(1);

	        while (empRS.next()) {
	            Employee e = new Employee();
	            e.setEmpId(empRS.getInt("empid"));
	            e.setFirstName(empRS.getString("firstname"));
	            e.setLastName(empRS.getString("lastname"));
	            e.setSalary(empRS.getDouble("salary"));
	            e.setAge(empRS.getInt("age"));
	            
	            employees.add(e);
	        }

	        con.commit(); // Commit the transaction to finish the cursor work
	        
	    } catch (Exception e) {
	        throw new RuntimeException("Error fetching employees", e);
	    } finally {
	        closeConnection(con);
	    }

	    return employees;
	}

	@Override
	public List<User> getUsers() {
		List<User> user = new ArrayList<>();
	    Connection con = null;

	    try {
	        con = createConnection();
	        
	        // Needed for transactions as PostgreSQL refcursors 
	        // only live inside a transaction
	        con.setAutoCommit(false);

	        CallableStatement cs = con.prepareCall("call getemployeesandusers(?, ?)");

	        // Registering the refcursor parameters
	        cs.registerOutParameter(1, Types.OTHER);
	        cs.registerOutParameter(2, Types.OTHER);

	        cs.execute();

	        // Retrieving the first refcursor as a ResultSet
	        ResultSet userRS = (ResultSet) cs.getObject(1);

	        while (userRS.next()) {
	        	User u = new User();
	            u.setId(userRS.getInt("empid"));
	            u.setName(userRS.getString("firstname"));
	            
	            user.add(u);
	        }

	        con.commit(); // Commit the transaction to finish the cursor work
	        
	    } catch (Exception e) {
	        throw new RuntimeException("Error fetching employees", e);
	    } finally {
	        closeConnection(con);
	    }

	    return user;
	}

}
