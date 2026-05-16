package com.yogesh.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileReadWriteUtil {

    public static void writeToFile() throws IOException {
        FileWriter fw = new FileWriter("data.txt", true);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String data = "";
        
        System.out.println("Enter the Data [QUIT or quit To Stop] :: ");
        
        while (!data.equalsIgnoreCase("quit")) {
            data = br.readLine();
            fw.write(data + "\n");
        }
        
        fw.close();
        System.out.println("++++ Data Written To File ++++");
    }

    public static void readFromFile() throws IOException {
        System.out.println("++++ File Contents Are ++++");
        FileReader fr = new FileReader("data.txt");
        BufferedReader br = new BufferedReader(fr);
        String data = "";
        
        while ((data = br.readLine()) != null) {
            System.out.println(data);
        }
        
        fr.close();
    }
}
