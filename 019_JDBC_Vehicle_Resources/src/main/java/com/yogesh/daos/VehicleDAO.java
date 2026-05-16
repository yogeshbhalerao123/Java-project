package com.yogesh.daos;

import java.util.List;

import com.yogesh.models.Vehicle;

public interface VehicleDAO {
	void createConnection();
    void closeConnection();
    void addVehicle(Vehicle vehicle);
    void updateVehicle(Vehicle vehicle);
    void deleteVehicle(int vehicleId);
    Vehicle findById(int vehicleId);
    List<Vehicle> findAll();
}
