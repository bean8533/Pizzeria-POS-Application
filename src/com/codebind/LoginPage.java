package com.codebind;

import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class LoginPage extends JFrame {
JPanel cards;
    private JPasswordField PasswordField;
    private JTextField UsernameField;
    private JPanel contentPane;
    private JButton LoginButton;
    private JLabel PasswordIncorrect;
    private JButton SignUpButton;

    private final File databaseFile = new File("database/accounts.txt");

    public LoginPage(){
        setTitle("Login");
        setContentPane(contentPane);
        pack();

        LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //method that will check passwords, determine if password is part of database, then load next page or set password incorrect's visibility to true.
                String inputUsername = UsernameField.getText();
                String Password = new String(PasswordField.getPassword());
                
                // Check login credentials
                if (validateLogin(inputUsername, Password)) {
                    PasswordIncorrect.setVisible(false);
                    setVisible(false);
                    // TODO: Go to the next page in program
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                } 
                else {
                    PasswordIncorrect.setVisible(true);
                    pack();
                }
            }
        });
        
        SignUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();
                setVisible(false);
                com.codebind.SignupPage signupPage = new com.codebind.SignupPage();
                signupPage.setVisible(true);
            }
        });
        setVisible(true);
    }

    private boolean validateLogin(String phone, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(databaseFile))) {
            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length >= 2) {
                    String storedPhone = parts[0];
                    String storedPassword = parts[1];
                    if (storedPhone.equals(phone) && storedPassword.equals(password)) {
                        return true; // login success
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false; // if no match found
    }
}
