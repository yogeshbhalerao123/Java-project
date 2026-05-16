package com.yogesh.dao.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.yogesh.dao.OrderDAO;
import com.yogesh.models.Order;

public class OrderDAOImpl implements OrderDAO {
	 private Connection con;

	    public OrderDAOImpl() {
	        try {
	            Class.forName(OrderDAO.DRIVERCLASSNAME);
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
	                    OrderDAO.CONURL,
	                    OrderDAO.DBUSERNAME,
	                    OrderDAO.DBPASSWORD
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
	    public void save(Order order) throws Exception {
	        final String sql = "INSERT INTO orders(id, customerId, amount) VALUES (?, ?, ?)";
	        createConnection();
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, order.getId());
	            ps.setInt(2, order.getCustomerId());
	            ps.setDouble(3, order.getAmount());
	            ps.executeUpdate();
	        }
	    }
	    
	    @Override
	    public List<Order> findOrdersByCustomerId(int customerId) throws Exception {
	        final String sql = "SELECT id, customerid, amount FROM orders WHERE customerid = ?";
	        List<Order> list = new ArrayList<>();
	        createConnection();
	        
	        try (PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, customerId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                list.add(new Order(
	                    rs.getInt("id"),
	                    rs.getInt("customerid"),
	                    rs.getDouble("amount")
	                ));
	            }
	        }
	        return list;
}

		
}