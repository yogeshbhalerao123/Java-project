package com.yogesh.test;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {

	public static void main(String[] args) {
LinkedHashMap<Integer, String> cities = new LinkedHashMap<Integer, String>();
		
		cities.put(101, "Mysore");
		cities.put(300, "Hyderabad");
		cities.put(1, "Delhi");
		cities.put(2, "Srinagar");
		
		
	for (Map.Entry<Integer, String> entry : cities.entrySet()) {
		System.out.println(entry.getKey() + " : " + entry.getValue());
	}

	}

}
