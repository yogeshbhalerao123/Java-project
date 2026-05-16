package com.yogesh.services;

import com.yogesh.models.Customer;

public interface CustomerService {
	void processPurchase(int customerId, double billAmount);
    void redeem(int customerId, double points);
    Customer getCustomer(int customerId);
}
