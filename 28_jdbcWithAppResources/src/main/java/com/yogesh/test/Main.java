package com.yogesh.test;
import com.yogesh.models.Customer;
import com.yogesh.services.*;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		 CustomerService service = new CustomerServiceImpl();
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter customer ID: ");
	        int customerId = scanner.nextInt();
	        
	        System.out.println("1. Add Loyalty Points (Purchase)");
	        System.out.println("2. Redeem Points");
	        System.out.print("Choose option: ");
	        int choice = scanner.nextInt();
	        
	        switch (choice) {
            case 1:
                System.out.print("Enter bill amount: ");
                double billAmount = scanner.nextDouble();
                service.processPurchase(customerId, billAmount);
                break;
                
            case 2:
                System.out.print("Enter points to redeem: ");
                double points = scanner.nextDouble();
                service.redeem(customerId, points);
                break;
                
            default:
                System.out.println("Invalid choice");
                return;
        }
	        
	        Customer updated = service.getCustomer(customerId);
	        
	        if (updated != null) {
	            System.out.println("\nUpdated Customer Details:");
	            System.out.println("Name: " + updated.getName());
	            System.out.println("Points: " + updated.getPoints());
	        } else {
	            System.out.println("Customer not found.");
	        }
	        
	        scanner.close();
	    }
	}


