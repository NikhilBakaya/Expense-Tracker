package dao;

import model.User;
import java.sql.*;

public class UserDAO {
    
    public User login(String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return new User(rs.getInt("id"), rs.getString("name"), 
                              rs.getString("email"), rs.getString("currency"));
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    
    public boolean register(String name, String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO users(name, email, password) VALUES(?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            
            int result = ps.executeUpdate();
            return result > 0;
        } catch(Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    
    public boolean emailExists(String email) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE email=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            return false;
        }
    }
}