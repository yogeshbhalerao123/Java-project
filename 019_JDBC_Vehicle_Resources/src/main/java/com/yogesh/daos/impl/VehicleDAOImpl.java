package com.yogesh.daos.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.yogesh.daos.VehicleDAO;
import com.yogesh.models.AppProperties;
import com.yogesh.models.Vehicle;

import vom.yogesh.helpers.PropertiesHelper;

public class VehicleDAOImpl implements VehicleDAO {
	 private Connection con;
	    private PreparedStatement ps;

	    private final static String conUrl;
	    private final static String dbDriver;
	    private final static String dbUsername;
	    private final static String dbPassword;
	    
	    
	    static {
	        PropertiesHelper helper=new PropertiesHelper();
	        conUrl=helper.getProperty(AppProperties.CONURL.toString());
	        dbDriver=helper.getProperty(AppProperties.DRIVERCLASSNAME.toString());
	        dbUsername=helper.getProperty(AppProperties.DBUSERNAME.toString());
	        dbPassword=helper.getProperty(AppProperties.DBPASSWORD.toString());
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
	            con=DriverManager.getConnection(conUrl, dbUsername, dbPassword);
	            System.out.println("++++ Connected To DB ++++");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	}

	@Override
	public void closeConnection() {
		if(con!=null) {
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
	public void addVehicle(Vehicle vehicle) {
		  final String insertSQL = "INSERT INTO Vehicle (vehicleId, make, model, price, year) VALUES (?, ?, ?, ?, ?)";
		    createConnection();
		    try {
		        ps = con.prepareStatement(insertSQL);
		        ps.setInt(1, vehicle.getVehicleId());
		        ps.setString(2, vehicle.getMake());
		        ps.setString(3, vehicle.getModel());
		        ps.setDouble(4, vehicle.getPrice());
		        ps.setInt(5, vehicle.getYear());
		        
		        int rowsInserted = ps.executeUpdate();
		        System.out.println(rowsInserted + " row(s) inserted.");
		    } catch (SQLException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
		    } finally {
		        closeConnection();
		    }

	}

	@Override
	public void updateVehicle(Vehicle vehicle) {
		 final String updateSQL = "UPDATE Vehicle SET make = ? , model = ? , year = ? , price = ? WHERE vehicleId = ?";
		    createConnection();
		    try {
		        ps=con.prepareStatement(updateSQL);
		        ps.setString(1, vehicle.getMake());
		        ps.setString(2, vehicle.getModel());
		        ps.setInt(3, vehicle.getYear());
		        ps.setDouble(4, vehicle.getPrice());
		        ps.setInt(5, vehicle.getVehicleId());
		        int rowsUpdated = ps.executeUpdate();
		        System.out.println(rowsUpdated + " row(s) updated.");
		    } catch (SQLException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
		    }finally {
		        closeConnection();
		    }

	}

	@Override
	public void deleteVehicle(int vehicleId) {
		 final String deleteSQL = "DELETE FROM Vehicle WHERE vehicleId = ?";
		    createConnection();
		    try {
		        ps=con.prepareStatement(deleteSQL);
		        ps.setInt(1, vehicleId);
		        int rowsDeleted = ps.executeUpdate();
		        System.out.println(rowsDeleted + " row(s) deleted.");
		    } catch (SQLException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
		    }finally {
		        closeConnection();
		    }

	}

	@Override
	public Vehicle findById(int vehicleId) {
		 final String sql = "SELECT vehicleId, make, model, price, year FROM Vehicle WHERE vehicleId = ?";
		    createConnection();
		    try {
		        ps=con.prepareStatement(sql);
		        ps.setInt(1, vehicleId);
		        ResultSet rs=ps.executeQuery();
		        if(rs.next()) {
		            return new Vehicle(
		                rs.getInt("vehicleId"),
		                rs.getString("make"),
		                rs.getString("model"),
		                rs.getDouble("price"),
		                rs.getInt("year")
		            );
		        }
		    } catch (SQLException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
		    }finally {
		        closeConnection();
		    }
		    return null;
		
	}

	@Override
	public List<Vehicle> findAll() {
		final String sql = "SELECT vehicleId, make, model, price, year FROM Vehicle";
	    List<Vehicle> vehicles = new ArrayList<Vehicle>();
	    createConnection();
	    try {
	        ps=con.prepareStatement(sql);
	        ResultSet rs=ps.executeQuery();
	        while (rs.next()) {
	            Vehicle vehicle = new Vehicle();
	            vehicle.setVehicleId(rs.getInt("vehicleId"));
	            vehicle.setMake(rs.getString("make"));
	            vehicle.setModel(rs.getString("model"));
	            vehicle.setPrice(rs.getDouble("price"));
	            vehicle.setYear(rs.getInt("year"));
	            
	            vehicles.add(vehicle);
	        }
	    } catch (SQLException e) {
	        // TODO Auto-generated catch block
	        e.printStackTrace();
	    }finally {
	        closeConnection();
	    }
	    return vehicles;
	}

}
