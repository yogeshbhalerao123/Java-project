package com.yogesh.util;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.yogesh.model.Student;

public class ObjectSeriallizerDeserializerUtil {

    public void serializeObject(Student student) {
        ObjectOutputStream oos=null;
        try {
            FileOutputStream fos=new FileOutputStream("serial.dat");
            oos=new ObjectOutputStream(fos);
            oos.writeObject(student);
            System.out.println("Serialized :: "+student);
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }finally {
            try {
                oos.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

    public void deSerializeObject() {
        Student s=null;
        ObjectInputStream ois=null;
        try {
            FileInputStream fis=new FileInputStream("serial.dat");
            ois=new ObjectInputStream(fis);
            s=(Student)ois.readObject();
            System.out.println("DESerialized :: "+s);
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

}
