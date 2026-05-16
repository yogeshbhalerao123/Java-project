package com.yogesh.services;

public interface CustomerServices {
	
	  void createCustomerWithOrders(int customerId, String name) throws Exception;
	    void printCustomerDetails(int customerId) throws Exception;
}




