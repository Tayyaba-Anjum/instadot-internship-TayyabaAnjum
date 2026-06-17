package org.example;

import javax.swing.*;

public class LoginPage {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Library Login");

        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Username Label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 100, 30);

        // Username Field
        JTextField userField = new JTextField();
        userField.setBounds(150, 50, 150, 30);

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 30);

        // Password Field
        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 100, 150, 30);

        // Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 160, 100, 30);

        frame.add(userLabel);
        frame.add(userField);

        frame.add(passLabel);
        frame.add(passField);

        frame.add(loginButton);

        loginButton.addActionListener(e -> {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("admin") &&
                    password.equals("1234")) {

                frame.dispose();

                LibraryManagementSystem.openDashboard();

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Invalid Credentials!"
                );
            }
        });



        frame.setVisible(true);
    }
}