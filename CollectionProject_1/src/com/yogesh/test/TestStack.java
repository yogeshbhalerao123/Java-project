package com.yogesh.test;

import java.util.Iterator;
import java.util.Stack;

import com.yogesh.models.Person;

public class TestStack {
	 public static void main(String[] args) {
	        // Initialize the Stack
	        Stack<Person> stck = new Stack<>();

	        // Add Person objects to the stack
	        Person p1 = new Person(10, "Ameya", "Joshi", 49);
	        stck.push(p1);
	        stck.push(new Person(20, "Avani", "Joshi", 42));
	        stck.push(new Person(30, "Amol", "Patil", 42));
	        stck.push(new Person(40, "Meghana", "Joshi", 42));
	        stck.push(new Person(50, "Yuvaraj", "Joshi", 40));
	        stck.push(new Person(60, "Sanjay", "Joshi", 42));

	        // Print the entire stack
	        System.out.println(stck);
	        System.out.println("============================================================");

	        // Use an Iterator to traverse the stack
	        Iterator<Person> itr = stck.iterator();
	        while (itr.hasNext()) {
	            Person p = itr.next();
	            System.out.println(p);
	        }

	        // Check if a specific person exists in the stack
	        // Note: This relies on the equals() method in the Person class
	        boolean exists = stck.contains(new Person(30, "Amol", "Patil", 42));
	        System.out.println("Person with ID 30 exists in stack :: " + exists);
	    }
}
