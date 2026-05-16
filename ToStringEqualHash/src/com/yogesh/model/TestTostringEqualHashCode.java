package com.yogesh.model;
import com.yogesh.model.*;
public class TestTostringEqualHashCode {

	public static void main(String[] args) {
	    // Creating first product using setters
	    Product p1 = new Product();
	    p1.setProductId(1);
	    p1.setProductName("Wireless Mouse");
	    p1.setProductPrice(250);
	    System.out.println("Product :: " + p1);

	    // Creating second product using constructor
	    Product p2 = new Product(1, "Wireless Mouse", 250);
	    
	    System.out.println("p1 :: " + p1.hashCode());
	    System.out.println("p2 :: " + p2.hashCode());

	    // Checking equality using .equals() method
	    if (p1.equals(p2)) {
	        System.out.println("EQUAL");
	    } else {
	        System.out.println("NOT EQUAL");
	    }

	    // Checking equality using == operator
	    if (p1 == p2) {
	        System.out.println("EQUAL");
	    } else {
	        System.out.println("NOT EQUAL");
	    }
	}


}
