package com.yogesh.util;

import java.util.Comparator;

import com.yogesh.models.person;

public class FileNameComparator implements Comparator <person> {

	@Override
	public int compare(person o1, person o2) {
		// TODO Auto-generated method stub
		return o1.getAge()-o2.getAge();
	}

	

}
