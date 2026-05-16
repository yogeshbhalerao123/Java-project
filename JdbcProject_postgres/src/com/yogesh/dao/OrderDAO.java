package com.yogesh.dao;

import java.util.List;

import com.yogesh.models.Order;

public interface OrderDAO {
	 String CONURL = "jdbc:postgresql://localhost:5432/Yogesh";
	    String DRIVERCLASSNAME = "org.postgresql.Driver";
	    String DBUSERNAME = "postgres";
	    String DBPASSWORD = "Mdi@2026#";
	    void createConnection();
	    void closeConnection();
	    void save(Order order) throws Exception;
	    List<Order> findOrdersByCustomerId(int customerId) throws Exception;
}
