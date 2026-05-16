package com.yogesh.test;

import java.util.Scanner;

import com.yogesh.models.Rectangle;

public class TestRectangle {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);
		  Rectangle[] rectArray = new Rectangle[5];

	        // Loop to create 5 objects with user input
	        for (int i = 0; i < 5; i++) {
	            System.out.println("\n--- Entering details for Rectangle " + (i + 1) + " ---");
	            System.out.print("Enter Length: ");
	            double l = sc.nextDouble();
	            System.out.print("Enter Breadth: ");
	            double b = sc.nextDouble();

	            // Creating object with parameterized constructor
	            rectArray[i] = new Rectangle(l, b);
	        }

	        // Loop to display information for all objects
	        System.out.println("\nDisplaying all Rectangles:");
	        for (Rectangle r : rectArray) {
	            r.displayInfo();
	        }
	        
	        sc.close();
	    }
	}


