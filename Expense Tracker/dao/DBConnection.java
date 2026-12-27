package dao;

import java.sql.*;

public class DBConnection {
    static String url = "jdbc:mysql://localhost:3306/expense_tracker";
    static String user = "root";
    static String pass = "@cholebhature";  // Change to your password
    
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            return DriverManager.getConnection(url, user, pass);
        } catch(Exception e) {
            System.out.println("DB Error: " + e.getMessage());
            return null;
        }
    }
}