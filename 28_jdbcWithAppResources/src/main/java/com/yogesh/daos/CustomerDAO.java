package com.yogesh.daos;

import com.yogesh.models.Customer;

public interface CustomerDAO {
	  void createConnection();
	    void closeConnection();
	    void addLoyaltyPoints(int customerId, double billAmount);
	    void redeemPoints(int customerId, double points);
	    Customer getCustomerById(int customerId);
}
