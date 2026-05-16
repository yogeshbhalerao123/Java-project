package com.yogesh.models;
import java.util.Objects;

	public class person implements Comparable<person> {
	    private int id;
	    private String firstName;
	    private String lastName;
	    private int age;

	    // Default Constructor
	    public person() {}

	    // Parameterized Constructor
	    public person(int id, String firstName, String lastName, int age) {
	        this.id = id;
	        this.firstName = firstName;
	        this.lastName = lastName;
	        this.age = age;
	    }

	    // Getters and Setters
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getFirstName() { return firstName; }
	    public void setFirstName(String firstName) { this.firstName = firstName; }

	    public String getLastName() { return lastName; }
	    public void setLastName(String lastName) { this.lastName = lastName; }

	    public int getAge() { return age; }
	    public void setAge(int age) { this.age = age; }

	    @Override
	    public String toString() {
	        return String.format("Person [id=%d, firstName=%s, lastName=%s, age=%d]", 
	                              id, firstName, lastName, age);
	    }

	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true; // Check for reference equality
	        if (o == null || getClass() != o.getClass()) return false; // Check for null and type
	        person Person = (person)o;
	        return id == Person.id; // Usually, ID is enough for equality in entities
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(id); // Clean, modern way to generate hash
	    }

	    @Override
	    public int compareTo(person o) {
	        // Using Integer.compare prevents potential overflow issues with subtraction
	        return Integer.compare(this.id, o.id);
	    }
	}


