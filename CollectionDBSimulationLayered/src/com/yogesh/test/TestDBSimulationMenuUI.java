package com.yogesh.test;

import java.util.Scanner;
import com.yogesh.daos.PersonDAO;
import com.yogesh.daos.impl.PersonDAOImpl;
import com.yogesh.models.Person;
import com.yogesh.services.PersonService;
import com.yogesh.services.impl.PersonServiceImpl;

public class TestDBSimulationMenuUI {

    public static void main(String[] args) {
        PersonDAO dao = new PersonDAOImpl();
        PersonService service = new PersonServiceImpl(dao);
        Scanner sc = new Scanner(System.in);
        
        boolean running = true; // Use a flag for a cleaner exit logic

        while (running) {
            printMenu();
            System.out.print("Enter Your Choice :: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> {
                        Person person = readPersonData(sc); // Pass the scanner
                        service.addPerson(person);
                    }
                    case 2 -> {
                        Person person = readPersonData(sc);
                        service.updatePerson(person);
                    }
                    case 3 -> {
                        System.out.print("Enter ID to Delete :: ");
                        int id = Integer.parseInt(sc.nextLine());
                        service.deletePerson(id);
                    }
                    case 4 -> {
                        System.out.print("Enter ID to Find :: ");
                        int id = Integer.parseInt(sc.nextLine());
                        // FIX: You must PRINT the result of findPerson
                        System.out.println(service.findPerson(id)); 
                    }
                    case 5 -> {
                        // This will print the whole list
                        System.out.println(service.listAll());
                    }
                    case 6 -> {
                        sortPersons(service, sc); // Pass the scanner
                    }
                    case 7 -> {
                        System.out.println("Exiting System... Goodbye!");
                        running = false; // Stop the loop
                    }
                    default -> System.out.println("\n!! Invalid Choice !! Please Enter Correct Choice\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        sc.close(); // Close scanner once when program ends
    }

    private static void sortPersons(PersonService service, Scanner sc) {
        System.out.println("1. Asc by id.\n2. Desc By id.\n3. Asc by FirstName\n4. Desc By FirstName");
        System.out.print("Enter Ur Choice :: ");
        try {
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> service.sortById();
                case 2 -> service.sortByIdDesc();
                case 3 -> service.sortByFirstNameAsc();
                case 4 -> service.sortByFirstNameDesc();
                default -> System.out.println("\nInvalid Choice\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid Choice.");
        }
    }

    private static Person readPersonData(Scanner sc) {
        System.out.print("Enter id :: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter FirstName :: ");
        String firstName = sc.nextLine();
        System.out.print("Enter LastName :: ");
        String lastName = sc.nextLine();
        System.out.print("Enter Age :: ");
        int age = Integer.parseInt(sc.nextLine());

        return new Person(id, firstName, lastName, age);
    }

    private static void printMenu() {
        System.out.println("\n--- Data Management System Menu ---");
        System.out.println("1. ADD Person.");
        System.out.println("2. MODIFY Person.");
        System.out.println("3. DELETE Person.");
        System.out.println("4. FIND Person.");
        System.out.println("5. FIND ALL.");
        System.out.println("6. SORT Persons.");
        System.out.println("7. EXIT.");
    }
}
