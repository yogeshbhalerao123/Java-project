package com.yogesh.services.impl;

import java.util.List;

import com.yogesh.dao.CustomerDAO;
import com.yogesh.dao.OrderDAO;
import com.yogesh.dao.impl.CustomerDAOImpl;
import com.yogesh.dao.impl.OrderDAOImpl;
import com.yogesh.models.Customer;
import com.yogesh.models.Order;
import com.yogesh.services.CustomerServices;

public class CustomerServiceImpl implements CustomerServices {
	
	 private CustomerDAO customerDAO;
	    private OrderDAO orderDAO;

	    public CustomerServiceImpl() {
	        customerDAO = new CustomerDAOImpl();
	        orderDAO = new OrderDAOImpl();
	    }

	    public void setCustomerDAO(CustomerDAO customerDAO) {
	        this.customerDAO = customerDAO;
	    }

	    public void setOrderDAO(OrderDAO orderDAO) {
	        this.orderDAO = orderDAO;
	    }

	    @Override
	    public void createCustomerWithOrders(int customerId, String name) throws Exception {
	        Customer c = new Customer(customerId, name);
	        customerDAO.save(c);
	    }

	    @Override
	    public void printCustomerDetails(int customerId) throws Exception {
	        Customer c = customerDAO.findById(customerId);
	        List<Order> orders = orderDAO.findOrdersByCustomerId(customerId);

	        System.out.println("Customer: " + c.getName());
	        System.out.println("Orders:");
	        for (Order o : orders) {
	            System.out.println(" Order " + o.getId() + " - Amount: " + o.getAmount());
	        }
	    }

}
