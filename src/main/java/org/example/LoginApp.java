package org.example;

import javax.swing.*;

public class LoginApp {

    public static void openDashboard() {

        JFrame dashboard = new JFrame("Dashboard");

        JLabel welcome = new JLabel("Welcome to Dashboard!");
        welcome.setBounds(100, 100, 200, 30);

        dashboard.add(welcome);

        dashboard.setSize(400, 300);
        dashboard.setLayout(null);
        dashboard.setVisible(true);
        dashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Login Window");

        frame.setSize(400, 300);
        frame.setLayout(null); // important for manual positioning

        // Username label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 100, 30);

        // Username input
        JTextField userField = new JTextField();
        userField.setBounds(150, 50, 150, 30);

        // Password label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 30);

        // Password input
        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 100, 150, 30);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 160, 100, 30);

        loginButton.addActionListener(e -> {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            if(username.equals("admin") && password.equals("1234")) {
                frame.dispose(); // closes login window
                openDashboard(); // opens dashboard
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Credentials!");
            }

        });

        // Add everything to frame
        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginButton);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}