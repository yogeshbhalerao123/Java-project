package com.yogesh.daos;

public interface UserDAO {
	String CONURL = "jdbc:postgresql://localhost:5432/Yogesh";
    String DRIVERCLASSNAME = "org.postgresql.Driver";
    String DBUSERNAME = "postgres";
    String DBPASSWORD = "Mdi@2026#";

    // Abstract Methods
    void createConnection();
    void addUser(int id, String name) throws Exception;
}
