package com.yogesh.services.impl;

import com.yogesh.daos.UserDAO;
import com.yogesh.daos.Impl.UserDAOImpl;
import com.yogesh.services.UserService;

public class UserServiceImpl implements UserService {
	private  UserDAO userDAO;
	 
 public UserServiceImpl() {
		super();
		this.userDAO = new UserDAOImpl();
	}


	@Override
	public void registerUser(int id, String name) throws Exception {
		userDAO.addUser(id, name);
		System.out.println("User added successfully.........."+name);

	}

}
