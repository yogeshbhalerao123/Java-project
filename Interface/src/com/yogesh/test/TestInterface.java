package com.yogesh.test;

import com.yogesh.interfaces.Speaker;
import com.yogesh.interfaces.impl.Politician;
import com.yogesh.interfaces.impl.Preacher;
import com.yogesh.interfaces.impl.Trainer;

public class TestInterface {

    public static void main(String[] args) {
        Speaker s1=new Politician();
        Speaker s2=new Trainer();
        Speaker s3=new Preacher();

        display(s1);
        display(s2);
        display(s3);

        //Speaker s[]=new Speaker[3];
        //s[0]=s1;
        //s[1]=s2;
        //s[2]=s3;

    }
    
    private static void display(Speaker speaker) {
        speaker.speak();
        speaker.topic();
    }
}
