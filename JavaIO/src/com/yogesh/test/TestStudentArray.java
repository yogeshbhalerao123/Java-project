package com.yogesh.test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.yogesh.util.StudentUtil;

public class TestStudentArray {

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int size = 0;
        System.out.println("Enter The No. Of Students : ");
        try {
            size = Integer.parseInt(br.readLine());
            StudentUtil util = new StudentUtil(size);
            util.addStudentsToArray();
            util.printStudents();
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
}