package com.yogesh.dao.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.yogesh.dao.CustomerDAO;
import com.yogesh.models.Customer;

public class CustomerDAOImpl implements CustomerDAO {

	private Connection con;
	private PreparedStatement ps;

	public CustomerDAOImpl() {
	    try {
	        Class.forName(CustomerDAO.DRIVERCLASSNAME);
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
	                CustomerDAO.CONURL,
	                CustomerDAO.DBUSERNAME,
	                CustomerDAO.DBPASSWORD
	        );
	        System.out.println("## Connected To DB with :: " + con.getClass().getName());

	    } catch (SQLException e) {
	        // TODO Auto-generated catch block
	        e.printStackTrace();
	    }
	}

	@Override
	public void closeConnection() {
	    if (con != null) {
	        try {
	            con.close();
	            System.out.println("## Connection with DB closed ##");
	        } catch (SQLException e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        }
	    }
	}

	@Override
	public void save(Customer customer) throws Exception {
	    final String sql = "INSERT INTO customer(id, name) VALUES (?, ?)";
	    createConnection();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, customer.getId());
	        ps.setString(2, customer.getName());
	        ps.executeUpdate();
	    }
	}

	@Override
	public Customer findById(int id) throws Exception {
	    final String sql = "SELECT id, name FROM customer WHERE id = ?";
	    createConnection();
	    try (PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return new Customer
	           (rs.getInt("id"), 
	           rs.getString("name"));
	        }
	    }
	    return null;
	}

}
