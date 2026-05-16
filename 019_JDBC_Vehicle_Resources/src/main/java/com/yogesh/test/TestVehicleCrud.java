package com.yogesh.test;

import java.util.List;
import com.yogesh.models.Vehicle;
import com.yogesh.services.VehicleService;
import com.yogesh.services.impl.*;
public class TestVehicleCrud {

	public static void main(String[] args) {
		VehicleService vehicleService=new VehicleServiceImpl();
	        vehicleService.addVehicle(new Vehicle(101, "Toyota", "Camry", 28000, 2022));
	        vehicleService.addVehicle(new Vehicle(102, "Honda", "Civic", 24000, 2021));
	        vehicleService.addVehicle(new Vehicle(103, "Ford", "F-150", 42000, 2023));
	        vehicleService.addVehicle(new Vehicle(104, "Tesla", "Model 3", 39000, 2024));
	        vehicleService.addVehicle(new Vehicle(105, "BMW", "X5", 61000, 2022));
	        List<Vehicle> vehicles=vehicleService.fetchAllVehicles();
	        System.out.println(vehicles);
	        Vehicle vehicle=vehicleService.fetchVehicle(103);
	        System.out.println(vehicle);

	}

}
