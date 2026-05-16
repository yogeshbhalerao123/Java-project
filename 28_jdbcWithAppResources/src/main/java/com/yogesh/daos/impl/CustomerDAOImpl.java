package com.yogesh.daos.impl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.yogesh.daos.CustomerDAO;
import com.yogesh.helpers.PropertiesHelper;
import com.yogesh.models.AppProperties;
import com.yogesh.models.Customer;

public class CustomerDAOImpl implements CustomerDAO {
	 private Connection con;
	    private CallableStatement cs;

	    private final static String conUrl;
	    private final static String dbDriver;
	    private final static String dbUsername;
	    private final static String dbPassword;
	    
	    
	    static {
	        PropertiesHelper helper = new PropertiesHelper();
	        conUrl = helper.getProperty(AppProperties.CONURL.toString());
	        dbDriver = helper.getProperty(AppProperties.DRIVERCLASSNAME.toString());
	        dbUsername = helper.getProperty(AppProperties.DBUSERNAME.toString());
	        dbPassword = helper.getProperty(AppProperties.DBPASSWORD.toString());

	        try {
	            Class.forName(dbDriver);
	            System.out.println("++++ DB Driver Loaded ++++");
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	    }
	@Override
	public void createConnection() {
		try {
            con = DriverManager.getConnection(conUrl, dbUsername, dbPassword);
            System.out.println("++++ Connected To DB ++++");
        } catch (SQLException e) {
            e.printStackTrace();
        }

	}

	@Override
	public void closeConnection() {
		 if (con != null) {
	            try {
	                con.close();
	                System.out.println("++++ DB Connection Closed ++++");
	            } catch (SQLException e) {
	                // TODO Auto-generated catch block
	                e.printStackTrace();
	            }
	        }

	}

	@Override
	public void addLoyaltyPoints(int customerId, double billAmount) {
		final String sql = "{CALL add_loyalty_points(?, ?)}";
        createConnection();
        try {
            cs = con.prepareCall(sql);
            cs.setInt(1, customerId);
            cs.setDouble(2, billAmount);
            cs.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection();
        }
    }
	

	@Override
	public void redeemPoints(int customerId, double points) {
		 final String sql = "{CALL redeem_points(?, ?)}";
	        createConnection();
	        try {
	            cs = con.prepareCall(sql);
	            cs.setInt(1, customerId);
	            cs.setDouble(2, points);
	            cs.execute();
	        } catch (SQLException e) {
	            // TODO Auto-generated catch block
	            e.printStackTrace();
	        } finally {
	            closeConnection();
	        }

	}

	@Override
	public Customer getCustomerById(int customerId) {
		final String sql = "SELECT customer_id, name, points FROM customers WHERE customer_id = ?";
        Customer customer = null;
        createConnection();
        try {
            cs = con.prepareCall(sql);
            cs.setInt(1, customerId);
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getShort("points")
                );
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        return customer;
	}

}
