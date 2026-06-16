/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package routineapp;

import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/routineapp";
    private static final String USER = "root";
    private static final String PASSWORD = "Arhab142@"; // your MySQL password

    public static Connection getConnection() throws SQLException {
        try {
        Class.forName("com.mysql.cj.jdbc.Driver"); // ADD THIS
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
    }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
