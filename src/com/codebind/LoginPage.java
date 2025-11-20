package com.codebind;

import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends JFrame {
JPanel cards;
    private JPasswordField PasswordField;
    private JTextField UsernameField;
    private JPanel contentPane;
    private JButton LoginButton;
    private JLabel PasswordIncorrect;
    private JButton SignUpButton;

    public LoginPage(){
        setTitle("Login");
        setContentPane(contentPane);
        pack();

        LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //method that will check passwords, determine if password is part of database, then load next page or set password incorrect's visibility to true.
                String inputUsername = UsernameField.getName();
                String Password = new String(PasswordField.getPassword());
                PasswordIncorrect.setVisible(true);
                setVisible(false);
            }
        });
        SignUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();
                setVisible(false);
                SignupPage signupPage = new SignupPage();
                signupPage.setVisible(true);
            }
        });
        setVisible(true);
    }
}
