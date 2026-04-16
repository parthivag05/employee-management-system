package ems;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection conn = null;

        try {

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ems",
                    "root",
                    "P@rthiv@2005");

            System.out.println("Database Connected Successfully");

        } 
        catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}