package com.yogesh.models;

public class Vehicle {
    private int vehicleId;
    private String make;
    private String model;
    private double price;
    private int year;

    public Vehicle() {
        super();
        // TODO Auto-generated constructor stub
    }

    public Vehicle(int vehicleId, String make, String model, double price, int year) {
        super();
        this.vehicleId = vehicleId;
        this.make = make;
        this.model = model;
        this.price = price;
        this.year = year;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Vehicle [vehicleId=" + vehicleId + ", make=" + make + ", model=" + model + 
               ", price=" + price + ", year=" + year + "]\n";
    }
}
