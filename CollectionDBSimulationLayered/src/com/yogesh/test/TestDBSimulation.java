package com.yogesh.test;

import com.yogesh.daos.PersonDAO;
import com.yogesh.daos.impl.PersonDAOImpl;
import com.yogesh.models.Person;
import com.yogesh.services.PersonService;
import com.yogesh.services.impl.PersonServiceImpl;

public class TestDBSimulation {

	public static void main(String[] args) {
		PersonDAO dao = new PersonDAOImpl();
		PersonService service = new PersonServiceImpl(dao);

		// Add persons
		service.addPerson(new Person(5, "Ramesh", "Bhalerao", 28));
		service.addPerson(new Person(3, "Tarabai", "Bhalerao", 30));
		service.addPerson(new Person(4, "Sudam", "Bhalerao", 25));
		service.addPerson(new Person(1, "Yogesh", "Bhalerao", 25));
		service.addPerson(new Person(2, "Bhalerao", "Family", 25));

		for (Person person : service.listAll()) {
			System.out.println(person);
		}
		
		  // Get by ID System.out.println("\nFind ID 2:");
		  System.out.println(service.findPerson(2));
		  
		  
		  //Update // System.out.println("\nUpdating ID 3..."); //
		  service.updatePerson(new Person(3, "Rahul", "Patil", 26)); //
		  System.out.println(service.findPerson(3));
		  
		  //Delete // System.out.println("\nDeleting ID 1..."); //
		  service.deletePerson(1);
		  
		  System.out.println("\nFinal List:"); for (Person person : service.listAll())
		  { System.out.println(person); }
		  
		  System.out.println("----------------------sortByIdAsc----------------------")
		  ; service.sortById();
		  
		  System.out.println("----------------------sortByIdDesc---------------------")
		  ; service.sortByIdDesc();
		  
		  System.out.println("----------------------sortByFirstNameAsc---------------")
		  ; service.sortByFirstNameAsc();
		  
		  System.out.println("----------------------sortByFirstNameDesc--------------")
		  ; service.sortByFirstNameDesc();
		 
	}
}
