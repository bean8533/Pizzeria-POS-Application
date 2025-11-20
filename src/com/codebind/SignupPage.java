package com.codebind;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignupPage extends JFrame {
    private JTextField UsernameInput;
    private JTextField PasswordInput;
    private JTextField NameInput;
    private JTextField AddressInput;
    private JLabel PassLengthReq;
    private JPanel contentPane;
    private JButton LoginButton;
    private JButton CreateAccountButton;
    private JLabel MissingValWarning;
    private JLabel PassLowerUpperReq;
    private JLabel PassSpecialReq;
    private JLabel PassNumberReq;
    private JLabel UserExistWarning;

    public SignupPage (){
        setTitle("Sign Up");
        setContentPane(contentPane);
        pack();

        LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();
                setVisible(false);
                LoginPage loginPage = new LoginPage();
                loginPage.setVisible(true);
            }
        });
        CreateAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean meetsPasswordRequirements = checkPasswordRequirements(PasswordInput.getText().toCharArray());
                boolean meetsAccountRequirements = true;
                //TODO: check for existing username in database
                UserExistWarning.setVisible(true);
                if(UsernameInput.getText().isEmpty()) meetsAccountRequirements = false;

                if(NameInput.getText().isEmpty()) meetsAccountRequirements = false;
                if(AddressInput.getText().isEmpty()) meetsAccountRequirements = false;
                
                if(meetsAccountRequirements){
                    //TODO: add account to database
                    // TODO: add account to loaded account
                } else {
                    MissingValWarning.setVisible(true);
                    pack();
                }
            }
        });
    }
    public Boolean checkPasswordRequirements(char[] pass){
        Boolean meetsReq = true;

        PassLengthReq.setForeground(Color.DARK_GRAY);
        PassNumberReq.setForeground(Color.DARK_GRAY);
        PassLowerUpperReq.setForeground(Color.DARK_GRAY);
        PassSpecialReq.setForeground(Color.DARK_GRAY);
        if(pass.length > 20 || pass.length < 8){
            meetsReq = false;
        PassLengthReq.setForeground(Color.RED);
        }
        boolean upCase = false;
        boolean lowCase = false;
        boolean numCase = false;
        boolean specialCase = false;
        for (int i = 0; i < pass.length; i++){
            if(Character.isUpperCase(pass[i])){
                upCase = true;
            }
            if (Character.isLowerCase(pass[i])) {
                lowCase = true;
            }
            if (Character.isDigit(pass[i])){
                numCase = true;
            }
            if(!Character.isLetterOrDigit(pass[i])){
                specialCase = true;
            }
        }
        if (!(upCase && lowCase)){
            meetsReq = false;
            PassLowerUpperReq.setForeground(Color.RED);
        }
        if(!numCase){
            meetsReq = false;
            PassNumberReq.setForeground(Color.RED);
        }
        if(!specialCase){
            meetsReq = false;
            PassSpecialReq.setForeground(Color.RED);
        }
        return meetsReq;
    }
}
