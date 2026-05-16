package com.yogesh.Comparator;

import java.util.Comparator;

import com.yogesh.models.Person;

public class FirstNameComparator implements Comparator<Person> {

	@Override
	public int compare(Person o1, Person o2) {
		// TODO Auto-generated method stub
		return o1.getFirstName().compareTo(o2.getFirstName());
	}

}
