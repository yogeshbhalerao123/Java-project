package com.yogesh.test;
import com.yogesh.services.*;
public class TestStudent {

	public static void main(String[] args) {
		StudentServices studentservices = new StudentServices(5);
				studentservices.createStudents();
		        studentservices.printStudents();
		        System.out.println(".....................................................");
		        
		        studentservices.sortStudentsOnRollNo();
		        studentservices.printStudents();

	}

}
