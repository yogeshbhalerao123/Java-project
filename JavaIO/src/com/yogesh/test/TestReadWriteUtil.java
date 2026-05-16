package com.yogesh.test;

import java.io.IOException;

import com.yogesh.util.FileReadWriteUtil;

public class TestReadWriteUtil {

    public static void main(String[] args) {
        try {
            FileReadWriteUtil.writeToFile();
            FileReadWriteUtil.readFromFile();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

}
