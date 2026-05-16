package com.yogesh.models;

public class GroceryOrder extends Order {
	 private int itemCount;

	    public GroceryOrder(String orderId, String customerName, int itemCount) {
	        super(orderId, customerName);
	        this.itemCount = itemCount;
	    }
	@Override
	public int calculateDeliveryTime() {
		// TODO Auto-generated method stub
		 return 15 + (itemCount * 2);
	}

}
