
package com.studentmanagement;

import java.sql.Connection;
import java.sql.SQLException;

import com.studentmanagement.config.DatabaseConnection;

public class App {

    public static void main(String[] args) {

        try (Connection connection = DatabaseConnection.getConnection()) {

            System.out.println("Database connected successfully!");
            System.out.println("Database: " +
                    connection.getCatalog());

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
