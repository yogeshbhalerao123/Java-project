package com.yogesh.test;

import com.yogesh.models.Order;
import com.yogesh.dao.OrderDAO;
import com.yogesh.dao.impl.OrderDAOImpl;
import com.yogesh.services.CustomerServices;
import com.yogesh.services.impl.CustomerServiceImpl;
public class TestCustomerOrders {
	public static void main(String[] args) {
		CustomerServices service = new CustomerServiceImpl();
		OrderDAO orderDAO = new OrderDAOImpl();
	    
	    try {
	        service.createCustomerWithOrders(1, "Ameya");
	        service.createCustomerWithOrders(2, "Avani");
	        
	        orderDAO.save(new Order(1, 1, 500));
	        orderDAO.save(new Order(2, 1, 400));
	        orderDAO.save(new Order(3, 1, 300));
	        
	        orderDAO.save(new Order(4, 2, 500));
	        orderDAO.save(new Order(5, 2, 400));
	        orderDAO.save(new Order(6, 2, 300));
	        
	        service.printCustomerDetails(1);
	        System.out.println("---------------------------------------------------------");
	        service.printCustomerDetails(2);
	        
	    } catch (Exception e) {
	        // TODO Auto-generated catch block
	        e.printStackTrace();
	    }
	}

}
