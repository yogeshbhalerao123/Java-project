package com.yogesh.model;

public class Person {
protected int uid;
protected String firstName;
protected String lastName;
public Person() {
	super();
	// TODO Auto-generated constructor stub
}
public Person(int uid, String firstName, String lastName) {
	super();
	this.uid = uid;
	this.firstName = firstName;
	this.lastName = lastName;
}
public int getUid() {
	return uid;
}
public void setUid(int uid) {
	this.uid = uid;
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

public void printInfo()
{
	System.out.println("Print Info Of Person");
}
}
