package com.yogesh.utils;

public class RhymePrinterUtility {

    public /*synchronized*/ void printRhyme(String rhyme) {
        String words[]=rhyme.split(",");
        for(String word : words) {
            System.out.println(word);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++");
    }
}
