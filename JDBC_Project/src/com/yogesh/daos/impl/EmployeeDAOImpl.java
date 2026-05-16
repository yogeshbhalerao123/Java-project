package com.yogesh.daos.impl;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.yogesh.daos.EmployeeDAO;
import com.yogesh.models.Employee;

public class EmployeeDAOImpl implements EmployeeDAO {

	private Connection con;
	private PreparedStatement ps;

	public EmployeeDAOImpl() {
	    try {
	        Class.forName(EmployeeDAO.DRIVERCLASSNAME);
	        System.out.println("## DB Driver Loaded ##");
	    } catch (ClassNotFoundException e) {
	        // TODO Auto-generated catch block
	        e.printStackTrace();
	    }
	}

	@Override
	public void createConnection() {
	    try {
	        con=DriverManager.getConnection(
	                EmployeeDAO.CONURL,
	                EmployeeDAO.DBUSERNAME,
	                EmployeeDAO.DBPASSWORD
	                );
	        System.out.println("## Connected To DB with :: "
	        +con.getClass().getName());
	        DatabaseMetaData dmd=con.getMetaData();
	        System.out.println("## DB Product :: "+dmd.getDatabaseProductName());
	        System.out.println("## DB Version :: "+dmd.getDatabaseProductVersion());
	        System.out.println("## DB Driver :: "+dmd.getDriverName());
	        System.out.println("## DB Driver Version :: "+dmd.getDriverVersion());
	    } catch (SQLException e) {
	        // TODO Auto-generated catch block
	        e.printStackTrace();
	    }
	}

	@Override
	public void addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Employee getEmployee(int empId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateEmployee(Employee employee) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteEmployee(int empId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void closeConnection() {
		try {
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
