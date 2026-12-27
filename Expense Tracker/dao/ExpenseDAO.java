package dao;

import model.Expense;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {
    
    // CREATE - Add Expense
    public boolean addExpense(int user_id, int cat_id, double amount, String desc, String date) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO expenses(user_id, category_id, amount, description, expense_date) " +
                        "VALUES(?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, user_id);
            ps.setInt(2, cat_id);
            ps.setDouble(3, amount);
            ps.setString(4, desc);
            ps.setString(5, date);
            
            int result = ps.executeUpdate();
            return result > 0;
        } catch(Exception e) {
            System.out.println("Add Error: " + e.getMessage());
            return false;
        }
    }
    
    // READ - Get All Expenses
    public List<Expense> getExpenses(int user_id) {
        List<Expense> expenses = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT e.id, e.user_id, e.category_id, c.name, e.amount, e.description, e.expense_date " +
                        "FROM expenses e, categories c WHERE e.category_id = c.id AND e.user_id = ? ORDER BY e.expense_date DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, user_id);
            
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Expense exp = new Expense(rs.getInt("id"), rs.getInt("user_id"), 
                                         rs.getInt("category_id"), rs.getString("name"),
                                         rs.getDouble("amount"), rs.getString("description"),
                                         rs.getString("expense_date"));
                expenses.add(exp);
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
        return expenses;
    }
    
    // READ - Get Expense by ID
    public Expense getExpenseById(int expense_id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT e.id, e.user_id, e.category_id, c.name, e.amount, e.description, e.expense_date " +
                        "FROM expenses e, categories c WHERE e.id=? AND e.category_id = c.id";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, expense_id);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return new Expense(rs.getInt("id"), rs.getInt("user_id"), 
                                 rs.getInt("category_id"), rs.getString("name"),
                                 rs.getDouble("amount"), rs.getString("description"),
                                 rs.getString("expense_date"));
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    
    // UPDATE - Edit Expense
    public boolean updateExpense(int exp_id, int cat_id, double amount, String desc, String date) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE expenses SET category_id=?, amount=?, description=?, expense_date=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cat_id);
            ps.setDouble(2, amount);
            ps.setString(3, desc);
            ps.setString(4, date);
            ps.setInt(5, exp_id);
            
            int result = ps.executeUpdate();
            return result > 0;
        } catch(Exception e) {
            System.out.println("Update Error: " + e.getMessage());
            return false;
        }
    }
    
    // DELETE - Delete Expense
    public boolean deleteExpense(int expense_id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM expenses WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, expense_id);
            
            int result = ps.executeUpdate();
            return result > 0;
        } catch(Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
            return false;
        }
    }
    
    // Get Total Expenses
    public double getTotalExpenses(int user_id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT SUM(amount) FROM expenses WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, user_id);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getDouble(1);
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
    
    // Get Total by Category
    public double getTotalByCategory(int user_id, int cat_id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT SUM(amount) FROM expenses WHERE user_id=? AND category_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, user_id);
            ps.setInt(2, cat_id);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getDouble(1);
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
    
    // Get Expense Count
    public int getExpenseCount(int user_id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT COUNT(*) FROM expenses WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, user_id);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                return rs.getInt(1);
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
}