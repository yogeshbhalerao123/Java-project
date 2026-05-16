package com.yogesh.daos.Impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.yogesh.daos.UserDAO;

public class UserDAOImpl implements UserDAO {

	 private Connection con;
	    private CallableStatement cs;

	    public UserDAOImpl() {
	        try {
	            // Loading the driver from the Interface constant
	            Class.forName(UserDAO.DRIVERCLASSNAME);
	            System.out.println("## DB Driver Loaded ##");
	        } catch (ClassNotFoundException e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void createConnection() {
	        try {
	            con = DriverManager.getConnection(
	                UserDAO.CONURL, 
	                UserDAO.DBUSERNAME, 
	                UserDAO.DBPASSWORD
	            );
	            System.out.println("## Connected To DB with :: " + con.getClass().getName());
	        } catch (SQLException e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void addUser(int id, String name) throws Exception {
	        // SQL query to call the stored procedure
	        String sql = "CALL add_user(?,?)";
	        
	        createConnection();

	        // Using try-with-resources for the CallableStatement
	        try (CallableStatement cs = con.prepareCall(sql)) {
	            cs.setInt(1, id);
	            cs.setString(2, name);
	            cs.execute();
	            System.out.println("User added successfully via stored procedure.");
	        }
	    }
}
