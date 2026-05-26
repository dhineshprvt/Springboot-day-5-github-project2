package com.day5;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/issue_tracker_db";

    private static final String USER = "postgres";

    private static final String PASSWORD = "5432";

    public static Connection getConnection() {

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            return conn;

        } catch (Exception e) {

            System.out.println("Database Connection Failed");
            e.printStackTrace();
        }

        return null;
    }
}