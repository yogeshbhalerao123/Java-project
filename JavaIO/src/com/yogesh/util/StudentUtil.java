package com.yogesh.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.yogesh.model.Student;

public class StudentUtil {

    private Student[] students;

    public StudentUtil(int SIZE) {
        students = new Student[SIZE];
        System.out.println("++++ Array Of " + SIZE + " students Created ++++");
    }

    public void addStudentsToArray() {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            for (int i = 0; i < students.length; i++) {
                System.out.println("Creating student [" + i + "]");
                System.out.println("Enter RollNo : ");

                int rollNo = Integer.parseInt(br.readLine());
                System.out.println("Enter Name : ");
                String name = br.readLine();
                System.out.println("Enter Percent : ");
                double percent = Double.parseDouble(br.readLine());
                Student student = new Student(rollNo, name, percent);
                students[i] = student;
            }
        } catch (NumberFormatException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            try {
                br.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

    public void printStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
