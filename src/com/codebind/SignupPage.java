package com.codebind;

import javax.swing.*;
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
    private JButton createAccountButton;
    private JLabel missingValWarning;
    private JLabel PassLowerUpperReq;
    private JLabel PassSpecialReq;
    private JLabel PassNumberReq;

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
        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean meetsAccountRequirements = checkPasswordRequirements(PasswordInput.getText().toCharArray());
                //TODO: check for existing username in database
                if(UsernameInput.getText().isEmpty()) meetsAccountRequirements = false;

                if(NameInput.getText().isEmpty()) meetsAccountRequirements = false;
                if(AddressInput.getText().isEmpty()) meetsAccountRequirements = false;
                if(meetsAccountRequirements){
                    //TODO: add account to database
                    // TODO: add account to loaded account
                }
            }
        });
    }
    public Boolean checkPasswordRequirements(char[] pass){
        Boolean meetsReq = true;
        PassLengthReq.setVisible(false);
        PassNumberReq.setVisible(false);
        PassLowerUpperReq.setVisible(false);
        PassSpecialReq.setVisible(false);
        if(pass.length > 20 || pass.length < 8){
        PassLengthReq.setVisible(true);
        }

        for (int i = 0; i < pass.length; i++){
            if(Character.isUpperCase(pass[i])){
                PassLowerUpperReq.setVisible(true);
                meetsReq = false;
            }
            if (Character.isLowerCase(pass[i])) {
                PassLowerUpperReq.setVisible(true);
                meetsReq = false;
            }
            if (Character.isDigit(pass[i])){
                PassNumberReq.setVisible(true);
                meetsReq = false;
            }
            if(!Character.isLetterOrDigit(pass[i])){
                PassSpecialReq.setVisible(true);
                meetsReq = false;
            }
        }
        pack();
        return meetsReq;
    }
}
