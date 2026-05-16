package com.yogesh.threads;

import com.yogesh.utils.RhymePrinterUtility;

public class RhymeReaderThread extends Thread {

    private String rhyme;
    private RhymePrinterUtility printer;
    public RhymeReaderThread(String rhyme, RhymePrinterUtility printer) {
        this.rhyme=rhyme;
        this.printer=printer;
        this.start();
    }
    public void run() {
        synchronized(printer) {
            printer.printRhyme(rhyme);
        }
    }
}