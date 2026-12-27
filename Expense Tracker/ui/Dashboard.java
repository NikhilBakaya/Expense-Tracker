package ui;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import model.User;
import model.Expense;
import dao.ExpenseDAO;

public class Dashboard extends JFrame {
    User currentUser;
    ExpenseDAO expenseDAO;
    JTable table;
    DefaultTableModel tableModel;
    JLabel totalLabel, countLabel;
    
    JTextField amountField, descField, dateField;
    JComboBox<String> categoryBox;
    JButton addBtn, editBtn, deleteBtn;
    
    int selectedExpenseId = -1;
    
    public Dashboard(User user) {
        this.currentUser = user;
        this.expenseDAO = new ExpenseDAO();
        
        setTitle("Expense Tracker - " + user.name);
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 120, 160));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel headerLabel = new JLabel("💰 EXPENSE TRACKER DASHBOARD");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerPanel.add(headerLabel, BorderLayout.WEST);
        
        JLabel userLabel = new JLabel("👤 " + user.name + " | " + user.currency);
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        headerPanel.add(userLabel, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(245, 248, 250));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Stats Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        statsPanel.setBackground(new Color(245, 248, 250));
        
        // Total Card
        JPanel totalCard = createStatCard("Total Expenses", "₹0.00", new Color(220, 80, 80));
        totalLabel = (JLabel) totalCard.getComponent(1);
        statsPanel.add(totalCard);
        
        // Count Card
        JPanel countCard = createStatCard("Total Records", "0", new Color(30, 120, 160));
        countLabel = (JLabel) countCard.getComponent(1);
        statsPanel.add(countCard);
        
        mainPanel.add(statsPanel);
        mainPanel.add(Box.createVerticalStrut(12));
        
        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 10));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));
        
        JLabel formTitle = new JLabel("➕ ADD / EDIT EXPENSE");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        formTitle.setForeground(new Color(30, 120, 160));
        formPanel.add(formTitle);
        formPanel.add(Box.createHorizontalStrut(15));
        
        formPanel.add(new JLabel("Amount:"));
        amountField = new JTextField(10);
        amountField.setBorder(new LineBorder(new Color(220, 220, 220), 1, true));
        amountField.setPreferredSize(new Dimension(100, 30));
        formPanel.add(amountField);
        
        formPanel.add(new JLabel("Category:"));
        categoryBox = new JComboBox<>(new String[]{"Food", "Transport", "Entertainment", "Shopping"});
        categoryBox.setPreferredSize(new Dimension(120, 30));
        formPanel.add(categoryBox);
        
        formPanel.add(new JLabel("Description:"));
        descField = new JTextField(15);
        descField.setBorder(new LineBorder(new Color(220, 220, 220), 1, true));
        descField.setPreferredSize(new Dimension(150, 30));
        formPanel.add(descField);
        
        formPanel.add(new JLabel("Date:"));
        dateField = new JTextField(12);
        dateField.setBorder(new LineBorder(new Color(220, 220, 220), 1, true));
        dateField.setPreferredSize(new Dimension(120, 30));
        formPanel.add(dateField);
        
        addBtn = new JButton("ADD");
        addBtn.setBackground(new Color(100, 200, 100));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        addBtn.setPreferredSize(new Dimension(70, 30));
        addBtn.setFocusPainted(false);
        addBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addBtn.addActionListener(e -> addExpense());
        formPanel.add(addBtn);
        
        editBtn = new JButton("UPDATE");
        editBtn.setBackground(new Color(255, 165, 0));
        editBtn.setForeground(Color.WHITE);
        editBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        editBtn.setPreferredSize(new Dimension(70, 30));
        editBtn.setFocusPainted(false);
        editBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        editBtn.addActionListener(e -> updateExpense());
        editBtn.setEnabled(false);
        formPanel.add(editBtn);
        
        deleteBtn = new JButton("DELETE");
        deleteBtn.setBackground(new Color(220, 80, 80));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        deleteBtn.setPreferredSize(new Dimension(70, 30));
        deleteBtn.setFocusPainted(false);
        deleteBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteBtn.addActionListener(e -> deleteExpense());
        deleteBtn.setEnabled(false);
        formPanel.add(deleteBtn);
        
        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(12));
        
        // Table Label
        JLabel tableLabel = new JLabel("📋 YOUR EXPENSE HISTORY");
        tableLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableLabel.setForeground(new Color(30, 120, 160));
        mainPanel.add(tableLabel);
        mainPanel.add(Box.createVerticalStrut(6));
        
        // Table
        tableModel = new DefaultTableModel(
            new Object[]{"ID", "Category", "Amount", "Description", "Date"}, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(230, 230, 230));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> selectExpense());
        
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(240, 240, 240));
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(1150, 350));
        scrollPane.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        mainPanel.add(scrollPane);
        mainPanel.add(Box.createVerticalStrut(12));
        
        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 248, 250));
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        JButton clearBtn = new JButton("CLEAR");
        clearBtn.setBackground(new Color(150, 150, 150));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        clearBtn.setPreferredSize(new Dimension(100, 40));
        clearBtn.setFocusPainted(false);
        clearBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        clearBtn.addActionListener(e -> clearForm());
        footerPanel.add(clearBtn);
        
        JButton logoutBtn = new JButton("LOGOUT");
        logoutBtn.setBackground(new Color(220, 80, 80));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        logoutBtn.setPreferredSize(new Dimension(100, 40));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });
        footerPanel.add(logoutBtn);
        
        mainPanel.add(footerPanel);
        
        JScrollPane mainScrollPane = new JScrollPane(mainPanel);
        mainScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(mainScrollPane);
        
        refreshTable();
        updateStats();
        setVisible(true);
    }
    
    JPanel createStatCard(String label, String value, Color color) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(12, 15, 12, 15)
        ));
        card.setMaximumSize(new Dimension(250, 80));
        
        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        labelComp.setForeground(new Color(100, 100, 100));
        card.add(labelComp);
        
        JLabel valueComp = new JLabel(value);
        valueComp.setFont(new Font("Segoe UI", Font.BOLD, 22));
        valueComp.setForeground(color);
        card.add(valueComp);
        
        return card;
    }
    
    void addExpense() {
        try {
            String amountStr = amountField.getText().trim();
            String category = (String) categoryBox.getSelectedItem();
            String description = descField.getText().trim();
            String date = dateField.getText().trim();
            
            if(amountStr.isEmpty() || description.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields!", 
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            double amount = Double.parseDouble(amountStr);
            int catId = getCategoryId(category);
            
            if(expenseDAO.addExpense(currentUser.id, catId, amount, description, date)) {
                JOptionPane.showMessageDialog(this, "✓ Expense added successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshTable();
                updateStats();
            }
        } catch(NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter valid amount!", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "⚠️ Error: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    void updateExpense() {
        if(selectedExpenseId == -1) {
            JOptionPane.showMessageDialog(this, "⚠️ Please select an expense to edit!", 
                "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            String amountStr = amountField.getText().trim();
            String category = (String) categoryBox.getSelectedItem();
            String description = descField.getText().trim();
            String date = dateField.getText().trim();
            
            if(amountStr.isEmpty() || description.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields!", 
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            double amount = Double.parseDouble(amountStr);
            int catId = getCategoryId(category);
            
            if(expenseDAO.updateExpense(selectedExpenseId, catId, amount, description, date)) {
                JOptionPane.showMessageDialog(this, "✓ Expense updated successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshTable();
                updateStats();
            }
        } catch(NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter valid amount!", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "⚠️ Error: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    void deleteExpense() {
        if(selectedExpenseId == -1) {
            JOptionPane.showMessageDialog(this, "⚠️ Please select an expense to delete!", 
                "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this expense?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if(result == JOptionPane.YES_OPTION) {
            if(expenseDAO.deleteExpense(selectedExpenseId)) {
                JOptionPane.showMessageDialog(this, "✓ Expense deleted successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshTable();
                updateStats();
            }
        }
    }
    
    void selectExpense() {
        int row = table.getSelectedRow();
        if(row != -1) {
            selectedExpenseId = (int) table.getValueAt(row, 0);
            Expense exp = expenseDAO.getExpenseById(selectedExpenseId);
            
            if(exp != null) {
                amountField.setText(String.valueOf(exp.amount));
                categoryBox.setSelectedItem(exp.category_name);
                descField.setText(exp.description);
                dateField.setText(exp.expense_date);
                
                addBtn.setEnabled(false);
                editBtn.setEnabled(true);
                deleteBtn.setEnabled(true);
            }
        }
    }
    
    void clearForm() {
        amountField.setText("");
        descField.setText("");
        dateField.setText("");
        categoryBox.setSelectedIndex(0);
        selectedExpenseId = -1;
        
        addBtn.setEnabled(true);
        editBtn.setEnabled(false);
        deleteBtn.setEnabled(false);
        
        table.clearSelection();
    }
    
    int getCategoryId(String name) {
        switch(name) {
            case "Food": return 1;
            case "Transport": return 2;
            case "Entertainment": return 3;
            case "Shopping": return 4;
        }
        return 1;
    }
    
    void refreshTable() {
        tableModel.setRowCount(0);
        List<Expense> expenses = expenseDAO.getExpenses(currentUser.id);
        
        for(Expense exp : expenses) {
            tableModel.addRow(new Object[]{
                exp.id,
                exp.category_name,
                "₹ " + String.format("%.2f", exp.amount),
                exp.description,
                exp.expense_date
            });
        }
    }
    
    void updateStats() {
        double total = expenseDAO.getTotalExpenses(currentUser.id);
        int count = expenseDAO.getExpenseCount(currentUser.id);
        
        totalLabel.setText("₹ " + String.format("%.2f", total));
        countLabel.setText(String.valueOf(count));
    }
}