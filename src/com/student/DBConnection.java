package com.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// This class handles the database connection
public class DBConnection {

    // MySQL connection details - change these according to your setup
    private static final String URL = "jdbc:mysql://localhost:3306/student_management";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root"; // change your MySQL password here

    // Method to get database connection
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            System.out.println("Make sure you have added mysql-connector-java jar to your project.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            System.out.println("Check your MySQL server, username, and password.");
            e.printStackTrace();
        }
        return conn;
    }
}
