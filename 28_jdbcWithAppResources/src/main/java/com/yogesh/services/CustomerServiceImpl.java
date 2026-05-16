package com.yogesh.services;

import com.yogesh.daos.CustomerDAO;
import com.yogesh.daos.impl.CustomerDAOImpl;
import com.yogesh.models.Customer;

public class CustomerServiceImpl implements CustomerService {
	 private final CustomerDAO customerDAO;

	    public CustomerServiceImpl() {
	        this.customerDAO = new CustomerDAOImpl();
	    }
	@Override
	public void processPurchase(int customerId, double billAmount) {
		 customerDAO.addLoyaltyPoints(customerId, billAmount);

	}

	@Override
	public void redeem(int customerId, double points) {
		customerDAO.redeemPoints(customerId, points);

	}

	@Override
	public Customer getCustomer(int customerId) {
		 return customerDAO.getCustomerById(customerId);
	}

}
