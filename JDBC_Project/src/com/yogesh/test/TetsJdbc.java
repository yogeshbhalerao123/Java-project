package com.yogesh.test;

import com.yogesh.daos.*;
import com.yogesh.daos.impl.*;

public class TetsJdbc {

	public static void main(String[] args) {
		EmployeeDAO employeeDAO = new EmployeeDAOImpl();
		employeeDAO.createConnection();
		employeeDAO.closeConnection();
	}

}
