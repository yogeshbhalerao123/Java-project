package com.yogesh.services.impl;

import java.util.List;

import com.yogesh.daos.VehicleDAO;
import com.yogesh.daos.impl.VehicleDAOImpl;
import com.yogesh.models.Vehicle;
import com.yogesh.services.VehicleService;

public class VehicleServiceImpl implements VehicleService {

	 private VehicleDAO vehicleDao;
	    public VehicleServiceImpl() {
	        vehicleDao=new VehicleDAOImpl();
	    }
	    @Override
	    public void addVehicle(Vehicle vehicle) {
	        vehicleDao.addVehicle(vehicle);
	    }

	    @Override
	    public void modifyVehicle(Vehicle vehicle) {
	        vehicleDao.updateVehicle(vehicle);
	    }

	    @Override
	    public void deleteVehicle(int vehicleId) {
	        vehicleDao.deleteVehicle(vehicleId);
	    }

	    @Override
	    public Vehicle fetchVehicle(int vehicleId) {
	        return vehicleDao.findById(vehicleId);
	    }

	    @Override
	    public List<Vehicle> fetchAllVehicles() {
	        return vehicleDao.findAll();
	    }
}
