package com.yogesh.services;

import java.util.List;

import com.yogesh.models.Employee;
import com.yogesh.models.User;

public interface EmployeeUserService {
List<Employee>fetchEmployees();
List<User>fetchUsers();
}
