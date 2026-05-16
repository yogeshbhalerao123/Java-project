package com.yogesh.services;

import java.util.List;

import com.yogesh.models.Vehicle;

public interface VehicleService {
	void addVehicle(Vehicle vehicle);
    void modifyVehicle(Vehicle vehicle);
    void deleteVehicle(int vehicleId);
    Vehicle fetchVehicle(int vehicleId);
    List<Vehicle> fetchAllVehicles();
}
