package com.yogesh.services.impl;

import java.util.List;

import com.yogesh.EmployeeUserDAO.EmployeeUserDAO;
import com.yogesh.EmployeeUserDAO.impl.EmployeeUserDAOImpl;
import com.yogesh.models.Employee;
import com.yogesh.models.User;

public class EmployeeUserServiceImpl implements com.yogesh.services.EmployeeUserService {
 private final EmployeeUserDAO dao = new EmployeeUserDAOImpl();
	@Override
	public List<Employee> fetchEmployees() {
		
		return dao.getEmployees();
	}

	@Override
	public List<User> fetchUsers() {
		// TODO Auto-generated method stub
		return dao.getUsers();
	}

}
