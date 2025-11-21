package com.codebind;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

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

    private final File databaseFile = new File("database/accounts.txt");

    public SignupPage (){
        setTitle("Sign Up");
        setContentPane(contentPane);
        pack();

        // Ensure database folder exists
        File folder = new File("database");
        if (!folder.exists()) folder.mkdirs();
        try {
            if (!databaseFile.exists()) databaseFile.createNewFile();
        } 
        catch (IOException ex) {
            ex.printStackTrace();
        }

        LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeAll();
                setVisible(false);
                com.codebind.LoginPage loginPage = new com.codebind.LoginPage();
                loginPage.setVisible(true);
            }
        });
        CreateAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Reset warnings
                MissingValWarning.setVisible(false);
                UserExistWarning.setVisible(false);

                boolean meetsPasswordRequirements = checkPasswordRequirements(PasswordInput.getText().toCharArray());
                boolean meetsAccountRequirements = true;

                String phoneNumber = UsernameInput.getText().trim(); // username = phone number
                String password = PasswordInput.getText().trim();
                String name = NameInput.getText().trim();
                String address = AddressInput.getText().trim();

                // Field validation
                if (phoneNumber.isEmpty() || password.isEmpty() || name.isEmpty() || address.isEmpty()) {
                    meetsAccountRequirements = false;
                }

                // Stop here if fields missing
                if (!meetsAccountRequirements) {
                    MissingValWarning.setVisible(true);
                    pack();
                    return;
                }

                // Stop here if password does not meet requirements
                if (!meetsPasswordRequirements) {
                    pack();
                    return;
                }

                // Checks if phone number exists
                if (phoneExists(phoneNumber)) {
                    UserExistWarning.setVisible(true);
                    pack();
                    return;
                }

                // If everything is valid, account is created
                writeAccountToFile(phoneNumber, password, name, address);

                // Optionally redirect to login automatically
                JOptionPane.showMessageDialog(null, "Account created successfully!");
                setVisible(false);
                new com.codebind.LoginPage().setVisible(true);
            }
        });
    }

    private boolean phoneExists(String phoneNumber) {
        try (BufferedReader br = new BufferedReader(new FileReader(databaseFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 1 && parts[0].equals(phoneNumber)) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private void writeAccountToFile(String phoneNumber, String password, String name, String address) {
        try (FileWriter fw = new FileWriter(databaseFile, true)) {
            fw.write(phoneNumber + "," + password + "," + name + "," + address + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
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
