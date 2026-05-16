package com.yogesh.models;

public class Customer {
private int customerId;
private String name;
private double points;
public Customer() {
	super();
	// TODO Auto-generated constructor stub
}
public Customer(int customerId, String name, double points) {
	super();
	this.customerId = customerId;
	this.name = name;
	this.points = points;
}
public int getCustomerId() {
	return customerId;
}
public void setCustomerId(int customerId) {
	this.customerId = customerId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getPoints() {
	return points;
}
public void setPoints(double points) {
	this.points = points;
}
@Override
public String toString() {
	return "Customer [customerId=" + customerId + ", name=" + name + ", points=" + points + "]";
}

}
