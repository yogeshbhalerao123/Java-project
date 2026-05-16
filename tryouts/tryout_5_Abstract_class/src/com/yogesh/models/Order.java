package com.yogesh.models;

public abstract  class Order {
	protected String orderId;
    protected String customerName;
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order(String orderId, String customerName) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
    
	// Abstract method (to be implemented by subclasses)
    public abstract int calculateDeliveryTime();

    // Concrete method
    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
    }
}
