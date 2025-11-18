package com.codebind;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;

public class LoginPage extends JFrame {
JPanel cards;
    private JPasswordField PasswordField;
    private JTextField UsernameField;
    private JPanel contentPane;
    private JButton LoginButton;
    private JLabel PasswordIncorrect;

    public LoginPage(){
        setTitle("Login");
        setContentPane(contentPane);
        pack();

        LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //method that will check passwords, determine if password is part of database, then load next page or set password incorrect's visibility to true.
                PasswordIncorrect.setVisible(true);
                setVisible(false);
            }
        });
        setVisible(true);
    }


}
