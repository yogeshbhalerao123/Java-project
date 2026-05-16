package com.yogesh.test;

import com.yogesh.threads.RhymeReaderThread;
import com.yogesh.utils.RhymePrinterUtility;

public class TestRhymes {

    public static void main(String[] args) {
        RhymePrinterUtility printer=new RhymePrinterUtility();
        String rhyme1="TWINKLE,TWINKLE,LITTLE,STAR,HOW,I,WONDER,WHAT,YOU,ARE";
        String rhyme2="JACK,AND,JILL,WENT,UP,THE,HILL,TO,FETCH,A,PELL,OF,WATER";
        RhymeReaderThread t1=new RhymeReaderThread(rhyme1, printer);
        RhymeReaderThread t2=new RhymeReaderThread(rhyme2, printer);
        //t1.start();t2.start();

    }
}
