package ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import dao.UserDAO;

public class RegisterFrame extends JFrame {
    JTextField nameField, emailField;
    JPasswordField passField, confPassField;
    JLabel msgLabel;
    
    public RegisterFrame() {
        setTitle("Expense Tracker - Register");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 250, 255));
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(245, 250, 255));
        mainPanel.setBorder(new EmptyBorder(40, 50, 40, 50));
        
        mainPanel.add(Box.createVerticalStrut(20));
        
        JLabel titleLabel = new JLabel("CREATE ACCOUNT");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(new Color(100, 200, 100));
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("Join Expense Tracker Today");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(120, 120, 120));
        subtitleLabel.setAlignmentX(CENTER_ALIGNMENT);
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createVerticalStrut(25));
        
        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        nameLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(nameLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameField.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        mainPanel.add(nameField);
        mainPanel.add(Box.createVerticalStrut(12));
        
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        emailLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(emailLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        emailField.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        mainPanel.add(emailField);
        mainPanel.add(Box.createVerticalStrut(12));
        
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(passLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        passField = new JPasswordField();
        passField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passField.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        mainPanel.add(passField);
        mainPanel.add(Box.createVerticalStrut(12));
        
        JLabel confLabel = new JLabel("Confirm Password");
        confLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        confLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(confLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        confPassField = new JPasswordField();
        confPassField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        confPassField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        confPassField.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        mainPanel.add(confPassField);
        mainPanel.add(Box.createVerticalStrut(20));
        
        JButton regBtn = new JButton("REGISTER");
        regBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        regBtn.setBackground(new Color(100, 200, 100));
        regBtn.setForeground(Color.WHITE);
        regBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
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
        regBtn.addActionListener(e -> handleRegister());
        mainPanel.add(regBtn);
        mainPanel.add(Box.createVerticalStrut(8));
        
        JButton backBtn = new JButton("BACK TO LOGIN");
        backBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        backBtn.setBackground(new Color(150, 150, 150));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backBtn.setBackground(new Color(130, 130, 130));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                backBtn.setBackground(new Color(150, 150, 150));
            }
        });
        backBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });
        mainPanel.add(backBtn);
        mainPanel.add(Box.createVerticalStrut(12));
        
        msgLabel = new JLabel("");
        msgLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        msgLabel.setAlignmentX(CENTER_ALIGNMENT);
        msgLabel.setForeground(Color.RED);
        mainPanel.add(msgLabel);
        
        add(mainPanel);
        setVisible(true);
    }
    
    void handleRegister() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passField.getPassword());
        String confPassword = new String(confPassField.getPassword());
        
        if(name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            msgLabel.setText("⚠️ Fill all fields!");
            msgLabel.setForeground(new Color(220, 50, 50));
            return;
        }
        
        if(!password.equals(confPassword)) {
            msgLabel.setText("⚠️ Passwords don't match!");
            msgLabel.setForeground(new Color(220, 50, 50));
            return;
        }
        
        UserDAO dao = new UserDAO();
        
        if(dao.emailExists(email)) {
            msgLabel.setText("⚠️ Email already registered!");
            msgLabel.setForeground(new Color(220, 50, 50));
            return;
        }
        
        if(dao.register(name, email, password)) {
            msgLabel.setText("✓ Registration successful! Redirecting...");
            msgLabel.setForeground(new Color(50, 150, 50));
            try { Thread.sleep(2000); } catch(Exception e) {}
            dispose();
            new LoginFrame();
        } else {
            msgLabel.setText("✗ Registration failed!");
            msgLabel.setForeground(new Color(220, 50, 50));
        }
    }
}