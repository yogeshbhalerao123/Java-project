package com.yogesh.services;



import java.util.Scanner;
import com.yogesh.model.*;

public class StudentServices {

    private Student students[];

    public StudentServices(int SIZE) {
        students = new Student[SIZE];
        System.out.println("++++ Array For " + SIZE + " students created ++++");
    }

    public void createStudents() {
        Scanner scanner = new Scanner(System.in);
        for (int indx = 0; indx < students.length; indx++) {

            System.out.println("Enter RollNo :: ");
            int rollNo = Integer.parseInt(scanner.nextLine());
            System.out.println("Enter First Name :: ");
            String firstName = scanner.nextLine();
            System.out.println("Enter Last Name :: ");
            String lastName = scanner.nextLine();
            System.out.println("Enter Percent :: ");
            double percent = Double.parseDouble(scanner.nextLine());

            //student = new Student(rollNo, firstName, lastName, percent);
            Student student = new Student();
            student.setRollNo(rollNo);
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setPercent(percent);

            students[indx] = student;
            System.out.println("++++ Created " + (indx + 1) + " Student Object ++++");
        }
        scanner.close();
    }

    public void printStudents() {
        for (Student student : students) {
            System.out.println("ROLL NO    => " + student.getRollNo());
            System.out.println("FIRST NAME => " + student.getFirstName());
            System.out.println("LAST NAME  => " + student.getLastName());
            System.out.println("PERCENT    => " + student.getPercent());
        }
        System.out.println("------------------------------------");
    }

    public void sortStudentsOnRollNo() {
        for (int i = 0; i < students.length; i++) {
            for (int j = i + 1; j < students.length; j++) {
                if (students[i].getRollNo() > students[j].getRollNo()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
    }
}
