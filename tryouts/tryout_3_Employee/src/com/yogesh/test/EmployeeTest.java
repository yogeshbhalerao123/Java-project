package com.yogesh.test;

import com.yogesh.services.EmployeeService;

public class EmployeeTest {

	public static void main(String[] args) {
	
	        EmployeeService service = new EmployeeService();
	        
	        service.createEmployees();
	        
	        System.out.println("\nAll Employees:");
	        service.printEmployees();
	        
	        service.sortEmployeesOnEmpNo();
	        service.printEmployees();
	        
	        service.sortEmployeesOnSalary();
	        service.printEmployees();
	    }
	}


