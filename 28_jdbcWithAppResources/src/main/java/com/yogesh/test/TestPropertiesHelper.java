package com.yogesh.test;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.yogesh.helpers.PropertiesHelper;
import com.yogesh.models.AppProperties;

public class TestPropertiesHelper {

    public static void main(String[] args) {
        PropertiesHelper helper = new PropertiesHelper();
        System.out.println(helper.getProperty(AppProperties.CONURL.toString()));
        
        System.out.println(helper.getProperty(AppProperties.DRIVERCLASSNAME.toString()));
        System.out.println(helper.getProperty(AppProperties.DBUSERNAME.toString()));
        System.out.println(helper.getProperty(AppProperties.DBPASSWORD.toString()));
        
        try {
            Class.forName(helper.getProperty(AppProperties.DRIVERCLASSNAME.toString()));
            System.out.println("++++ Driver Loaded ++++");
            
            Connection con = DriverManager.getConnection(
                helper.getProperty(AppProperties.CONURL.toString()),
                helper.getProperty(AppProperties.DBUSERNAME.toString()),
                helper.getProperty(AppProperties.DBPASSWORD.toString())
            );
            
            System.out.println("++++ Connected To DB ++++");
            
            DatabaseMetaData dmd = con.getMetaData();
            System.out.println("Database Product : " + dmd.getDatabaseProductName());
            System.out.println("Database Version : " + dmd.getDatabaseProductVersion());
            System.out.println("Driver : " + dmd.getDriverName());
            System.out.println("Driver Version : " + dmd.getDriverVersion());
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
