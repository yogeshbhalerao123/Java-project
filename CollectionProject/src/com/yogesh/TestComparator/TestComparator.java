package com.yogesh.TestComparator;
import java.util.*;

import com.yogesh.models.person;

public class TestComparator {
	

	    public static void main(String[] args) {
	        List<person> list = new ArrayList<>();
	        list.add(new person(5, "Yogesh", "Yogesh", 22));
	        list.add(new person(3, "Mayur", "Mayur", 27));
	        list.add(new person(4, "Arjun", "Arjun", 23));
	        list.add(new person(1, "Sagar", "Sagar", 25));
	        list.add(new person(2, "Vijay", "Vijay", 24));

	        printSection("List - No Sorting Criteria", list);

	        // 1. Default Sorting (Uses the compareTo method in Person class - likely ID)
	        Collections.sort(list);
	        printSection("List - Default Sorting (ID)", list);

	        // 2. Sorting by FirstName (Modern Lambda approach)
	        list.sort(Comparator.comparing(person::getFirstName));
	        printSection("List - Sorting by FirstName", list);

	        // 3. Sorting by Age
	        list.sort(Comparator.comparingInt(person::getAge));
	        printSection("List - Sorting by Age", list);

	        System.out.println("============================================================");

	        // 4. Descending by ID
	        list.sort(Comparator.comparingInt(person::getId).reversed());
	        printSection("List - Sorting by ID (Descending)", list);

	        // 5. Descending by FirstName
	        list.sort(Comparator.comparing(person::getFirstName).reversed());
	        printSection("List - Sorting by FirstName (Descending)", list);

	        // 6. Descending by Age
	        list.sort(Comparator.comparingInt(person::getAge).reversed());
	        printSection("List - Sorting by Age (Descending)", list);
	    }

	    // Helper method to keep main clean
	    private static void printSection(String title, List<person> list) {
	        System.out.println("------------------------------------------------------------");
	        System.out.println(title);
	        System.out.println("------------------------------------------------------------");
	        list.forEach(System.out::println);
	        System.out.println();
	    }
	}



