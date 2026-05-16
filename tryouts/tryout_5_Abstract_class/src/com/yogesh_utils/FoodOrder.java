package com.yogesh_utils;

import com.yogesh.models.Order;

public class FoodOrder extends Order {
	private int distanceInKm;
	  public FoodOrder(String orderId, String customerName, int distanceInKm) {
	        super(orderId, customerName);
	        this.distanceInKm = distanceInKm;
	    }
	@Override
	public int calculateDeliveryTime() {
		// TODO Auto-generated method stub
		return distanceInKm * 10;
	}

}
