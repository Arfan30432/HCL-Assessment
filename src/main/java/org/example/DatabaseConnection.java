
package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseConnection {

    public static void main(String[] args) {

        // MySQL database details
        String host = "localhost";
        String port = "3306";
        String database = "qadbt";

        String url = "jdbc:mysql://" + host + ":" +
                port + "/" + database;

        // Read MySQL credentials from environment variables
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (username == null || password == null) {
            System.out.println(
                    "Please configure DB_USER and DB_PASSWORD.");
            return;
        }

        // SQL query
        String query =
                "SELECT id, name, username FROM gitcredentials";

        try (
                // Establish database connection
                Connection con = DriverManager.getConnection(
                        url, username, password);

                // Prepare SQL query
                PreparedStatement ps = con.prepareStatement(query);

                // Execute query
                ResultSet rs = ps.executeQuery()
        ) {

            System.out.println(
                    "Database connected successfully!");

            System.out.println(
                    "----- Retrieved Database Records -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("ID: " +
                        rs.getInt("id"));

                System.out.println("Name: " +
                        rs.getString("name"));

                System.out.println("Username: " +
                        rs.getString("username"));

                System.out.println("--------------------------------");
            }

            if (!found) {
                System.out.println("No records found.");
            }

            System.out.println("Data retrieval completed!");

        } catch (SQLException e) {

            System.out.println(
                    "Database connection or query failed!");

            e.printStackTrace();
        }
    }
}
