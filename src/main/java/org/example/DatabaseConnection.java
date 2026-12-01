package org.example;
import java.sql.*;
public class DatabaseConnection {
    public static void main(String[] args) throws SQLException {
        String host = "localhost";
        String port = "3306";
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        if (username == null || password == null) {
            System.out.println("Please configure DB_USER and DB_PASSWORD.");
            return;
        }
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://" + host + ":" + port + "/qadbt",
                username, password);
        System.out.println("Database connected successfully!");
        Statement s = con.createStatement();
        ResultSet rs = s.executeQuery("select * from gitcredentials");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Username: " + rs.getString("username"));
        }
        System.out.println("Data retrieval completed!");
        rs.close();
        s.close();
        con.close();
    }
}