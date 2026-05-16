package com.yogesh.Tets;
import com.yogesh.model.Person;
import com.yogesh.model.Student;
public class TetsInheritance {

	public static void main(String[] args) {
		Person person = new Person();
		System.out.println("=============================");
		Student student = new Student();
		System.out.println("=============================");
		
		Student student2 = new Student(101,"Yogesh","Joshi",1998,"Shirdi",70);
		student2.printInfo();
		
		Person p = new Student(102,"Avani","Joshi",1988,"BE",76);
		p.printInfo();
	}

}
