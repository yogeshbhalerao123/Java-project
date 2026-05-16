package com.yogesh.test;

import com.yogesh.services.*;
import com.yogesh.services.impl.*;

import java.util.List;

import com.yogesh.EmployeeUserDAO.*;
import com.yogesh.models.Employee;
import com.yogesh.models.User;
import com.yogesh.services.impl.*;
import com.yogesh.services.EmployeeUserService;
public class testStoredProcedure {

	public static void main(String[] args) {
	/*	 UserService userService = new UserServiceImpl();
		 try {
	            // Calling registerUser for multiple users
	            userService.registerUser(001, "Ameya Joshi");
	            userService.registerUser(002, "Avani Joshi");
	            userService.registerUser(003, "Anushri Kulkarni");
	            userService.registerUser(004, "Shri Kulkarni");
	            
	        } catch (Exception e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }*/
		 UserService userService = new UserServiceImpl();
	        EmployeeUserService service = new EmployeeUserServiceImpl();
	        
	        try {
	            // Commented out registration calls
	            // userService.registerUser(002, "Avani Joshi");
	            // userService.registerUser(003, "Anushri Kulkarni");
	            // userService.registerUser(004, "Shri Kulkarni");
	            
	            // Fetching lists from the service
	            List<Employee> emps = service.fetchEmployees();
	            List<User> usrs = service.fetchUsers();
	            
	            // Printing results
	            System.out.println(emps);
	            System.out.println("=========================================================================");
	            System.out.println(usrs);
	            
	        } catch (Exception e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	    }
		
	    }
		
	


