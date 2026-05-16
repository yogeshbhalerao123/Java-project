package com.yogesh.dao;

import com.yogesh.models.Customer;

public interface CustomerDAO {
	String CONURL = "jdbc:postgresql://localhost:5432/Yogesh";
    String DRIVERCLASSNAME = "org.postgresql.Driver";
    String DBUSERNAME = "postgres";
    String DBPASSWORD = "Mdi@2026#";
    void createConnection();
    void closeConnection();
    void save(Customer customer) throws Exception;
    Customer findById(int id) throws Exception;
}
