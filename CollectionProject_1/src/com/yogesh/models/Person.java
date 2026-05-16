package com.yogesh.models;

public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private int age;

    // Default Constructor
    public Person() {
        // super() is implicit, removed for cleanliness
    }

    // Parameterized Constructor
    public Person(int id, String firstName, String lastName, int age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person [id=" + id + ", firstName=" + firstName + 
               ", lastName=" + lastName + ", age=" + age + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        // 1. Check for reference equality
        if (this == obj) return true;
        
        // 2. Check for null and ensure types match to avoid ClassCastException
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // 3. Safe cast
        Person person = (Person) obj;
        return id == person.id;
    }
}
