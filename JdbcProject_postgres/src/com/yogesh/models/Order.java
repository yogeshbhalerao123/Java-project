package com.yogesh.models;

public class Order {
private int id;
private int CustomerId;
private double amount;
public Order() {
	super();
	// TODO Auto-generated constructor stub
}
public Order(int id, int customerId, double amount) {
	super();
	this.id = id;
	CustomerId = customerId;
	this.amount = amount;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getCustomerId() {
	return CustomerId;
}
public void setCustomerId(int customerId) {
	CustomerId = customerId;
}
public double getAmount() {
	return amount;
}
public void setAmount(double amount) {
	this.amount = amount;
}
@Override
public String toString() {
	return "Order [id=" + id + ", CustomerId=" + CustomerId + ", amount=" + amount + "]";
}

}
