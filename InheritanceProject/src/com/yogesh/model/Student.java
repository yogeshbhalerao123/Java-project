package com.yogesh.model;

public class Student extends Person 
{
private int yearofPassing;
private String courseName;
private double percent;
public Student() {
	super();
	// TODO Auto-generated constructor stub
}
//public Student(int uid, String firstName, String lastName) {
//	super(uid, firstName, lastName);
//	// TODO Auto-generated constructor stub
//}
public Student(int uid, String firstName, String lastName,int yearofPassing, String courseName, double percent) {
	super(uid, firstName, lastName);
	this.yearofPassing = yearofPassing;
	this.courseName = courseName;
	this.percent = percent;
}
public int getYearofPassing() {
	return yearofPassing;
}
public void setYearofPassing(int yearofPassing) {
	this.yearofPassing = yearofPassing;
}
public String getCourseName() {
	return courseName;
}
public void setCourseName(String courseName) {
	this.courseName = courseName;
}
public double getPercent() {
	return percent;
}
public void setPercent(double percent) {
	this.percent = percent;
}

public void printInfo()
{
System.out.println("UID           :"+uid);	
System.out.println("FirstName           :"+firstName);
System.out.println("LastName           :"+lastName);
System.out.println("Passing Year           :"+yearofPassing);
System.out.println("Course           :"+courseName);
System.out.println("Percent           :"+percent);
}
}
