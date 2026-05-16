package com.yogesh.test;

import com.yogesh.model.Student;
import com.yogesh.util.ObjectSeriallizerDeserializerUtil;

public class TestSeriallization {

    public static void main(String[] args) {
        Student student=new Student(10,"Ameya",77);
        ObjectSeriallizerDeserializerUtil obj=new 
        		ObjectSeriallizerDeserializerUtil();
        obj.serializeObject(student);
        obj.deSerializeObject();
    }

}
