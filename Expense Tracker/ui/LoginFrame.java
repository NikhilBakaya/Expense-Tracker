package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import dao.UserDAO;
import model.User;

public class LoginFrame extends JFrame {
    JTextField emailField;
    JPasswordField passField;
    JLabel msgLabel;
    
    public LoginFrame() {
        setTitle("Expense Tracker - Login");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(240, 248, 255));
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(240, 248, 255));
        mainPanel.setBorder(new EmptyBorder(40, 50, 40, 50));
        
        mainPanel.add(Box.createVerticalStrut(30));
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(240, 248, 255));
        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        
        JLabel logoLabel = new JLabel("💰 EXPENSE TRACKER");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logoLabel.setForeground(new Color(30, 120, 160));
        logoLabel.setAlignmentX(CENTER_ALIGNMENT);
        titlePanel.add(logoLabel);
        
        JLabel subtitleLabel = new JLabel("Track Your Money Smartly");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(120, 120, 120));
        subtitleLabel.setAlignmentX(CENTER_ALIGNMENT);
        titlePanel.add(subtitleLabel);
        
        mainPanel.add(titlePanel);
        mainPanel.add(Box.createVerticalStrut(30));
        
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        emailLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(emailLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        
        emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        emailField.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        emailField.setBackground(Color.WHITE);
        mainPanel.add(emailField);
        mainPanel.add(Box.createVerticalStrut(15));
        
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(passLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        
        passField = new JPasswordField();
        passField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passField.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        passField.setBackground(Color.WHITE);
        mainPanel.add(passField);
        mainPanel.add(Box.createVerticalStrut(20));
        
        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        loginBtn.setBackground(new Color(30, 120, 160));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setBorder(new EmptyBorder(10, 20, 10, 20));
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(20, 100, 140));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(30, 120, 160));
            }
        });
        loginBtn.addActionListener(e -> handleLogin());
        mainPanel.add(loginBtn);
        mainPanel.add(Box.createVerticalStrut(10));
        
        JButton regBtn = new JButton("CREATE NEW ACCOUNT");
        regBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        regBtn.setBackground(new Color(100, 200, 100));
        regBtn.setForeground(Color.WHITE);
        regBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        regBtn.setBorder(new EmptyBorder(10, 20, 10, 20));
        regBtn.setFocusPainted(false);
        regBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        regBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                regBtn.setBackground(new Color(80, 180, 80));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                regBtn.setBackground(new Color(100, 200, 100));
            }
        });
        regBtn.addActionListener(e -> {
            dispose();
            new RegisterFrame();
        });
        mainPanel.add(regBtn);
        mainPanel.add(Box.createVerticalStrut(15));
        
        msgLabel = new JLabel("");
        msgLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        msgLabel.setAlignmentX(CENTER_ALIGNMENT);
        msgLabel.setForeground(Color.RED);
        mainPanel.add(msgLabel);
        
        mainPanel.add(Box.createVerticalGlue());
        
        JLabel footerLabel = new JLabel("© 2026 Expense Tracker | Manage Your Money Wisely");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        footerLabel.setForeground(new Color(150, 150, 150));
        footerLabel.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(footerLabel);
        
        add(mainPanel);
        setVisible(true);
    }
    
    void handleLogin() {
        String email = emailField.getText().trim();
        String password = new String(passField.getPassword());
        
        if(email.isEmpty() || password.isEmpty()) {
            msgLabel.setText("⚠️ Please fill all fields!");
            msgLabel.setForeground(new Color(220, 50, 50));
            return;
        }
        
        UserDAO dao = new UserDAO();
        User user = dao.login(email, password);
        
        if(user != null) {
            msgLabel.setText("✓ Login successful!");
            msgLabel.setForeground(new Color(50, 150, 50));
            try { Thread.sleep(1000); } catch(Exception e) {}
            dispose();
            new Dashboard(user);
        } else {
            msgLabel.setText("✗ Invalid email or password!");
            msgLabel.setForeground(new Color(220, 50, 50));
        }
    }
}