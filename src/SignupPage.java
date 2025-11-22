package src;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SignupPage extends JPanel {

    private final File databaseFile = new File("database/accounts.txt");

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField nameField;
    private JTextField addressField;

    // Password Requirement Labels
    private JLabel passLenLabel, passCaseLabel, passNumLabel, passSpecLabel;

    // Payment Fields
    private JPanel paymentDropdownPanel;
    private JButton togglePaymentBtn;
    private JTextField cardNumField, expDateField, cvvField;
    private boolean isPaymentValid = false;

    // Error Panel
    private JPanel errorPanel;
    private JLabel errorLabel;

    public SignupPage() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        // 1. Add Banner (Reused style)
        add(Main.bannerPanel(), BorderLayout.NORTH);

        // 2. Main Scrollable Content
        JPanel contentWrapper = new JPanel(new GridBagLayout());
        contentWrapper.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(420, 850)); // Tall enough for everything

        // --- HEADER ---
        JLabel titleLabel = new JLabel("Sign Up");
        titleLabel.setFont(Theme.CanvaSansBold.deriveFont(32f));
        titleLabel.setForeground(Theme.primaryRed);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(titleLabel);

        JLabel subTitleLabel = new JLabel("<html>Already have an account? <font color='#F05B48'><u>Log in</u></font></html>");
        subTitleLabel.setFont(Theme.CanvaSans.deriveFont(16f));
        subTitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        subTitleLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        subTitleLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) { Main.showScreen("LOGIN"); }
        });
        formPanel.add(subTitleLabel);

        formPanel.add(Box.createVerticalStrut(10));
        JPanel divider = new JPanel();
        divider.setBackground(Theme.primaryRed);
        divider.setMaximumSize(new Dimension(500, 2));
        divider.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(divider);
        formPanel.add(Box.createVerticalStrut(20));

        // --- FORM FIELDS ---

        // Username
        formPanel.add(createLabel("Username*"));
        usernameField = createPlaceholderField("(+1) 123-456-7890");
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(15));

        // Password
        formPanel.add(createLabel("Password*"));
        passwordField = createPlaceholderPasswordField("Password");
        // Add listener for real-time validation
        passwordField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { validatePasswordUI(); }
            public void removeUpdate(DocumentEvent e) { validatePasswordUI(); }
            public void changedUpdate(DocumentEvent e) { validatePasswordUI(); }
        });
        formPanel.add(passwordField);

        // Password Requirements Checklist
        JPanel reqPanel = new JPanel();
        reqPanel.setLayout(new BoxLayout(reqPanel, BoxLayout.Y_AXIS));
        reqPanel.setBackground(Color.WHITE);
        reqPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        reqPanel.setBorder(new EmptyBorder(5, 5, 10, 0));

        passLenLabel = createReqLabel("Between 8-20 characters");
        passCaseLabel = createReqLabel("1 capital & lower case letter");
        passNumLabel = createReqLabel("1 number");
        passSpecLabel = createReqLabel("1 special character");

        reqPanel.add(passLenLabel);
        reqPanel.add(passCaseLabel);
        reqPanel.add(passNumLabel);
        reqPanel.add(passSpecLabel);
        formPanel.add(reqPanel);

        // Name
        formPanel.add(createLabel("Name*"));
        nameField = createPlaceholderField("Full Name");
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(15));

        // Address
        formPanel.add(createLabel("Address*"));
        addressField = createPlaceholderField("Address");
        formPanel.add(addressField);
        formPanel.add(Box.createVerticalStrut(20));

        // --- PAYMENT SECTION ---
        togglePaymentBtn = new JButton("Add Payment Information  ▼");
        togglePaymentBtn.setFont(Theme.CanvaSans.deriveFont(18f));
        togglePaymentBtn.setBackground(Theme.secondaryTan);
        togglePaymentBtn.setForeground(Color.WHITE);
        togglePaymentBtn.setOpaque(true);
        togglePaymentBtn.setBorderPainted(false);
        togglePaymentBtn.setMaximumSize(new Dimension(500, 40));
        togglePaymentBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        togglePaymentBtn.addActionListener(e -> togglePaymentPanel());
        formPanel.add(togglePaymentBtn);

        // The Hidden Dropdown
        createPaymentDropdown();
        formPanel.add(paymentDropdownPanel);
        formPanel.add(Box.createVerticalStrut(20));

        // --- CREATE BUTTON ---
        JButton createBtn = new JButton("Create Account");
        createBtn.setFont(Theme.CanvaSansBold.deriveFont(20f));
        createBtn.setForeground(Color.WHITE);
        createBtn.setBackground(Theme.primaryRed);
        createBtn.setOpaque(true);
        createBtn.setBorderPainted(false);
        createBtn.setMaximumSize(new Dimension(500, 50));
        createBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        createBtn.addActionListener(e -> performSignup());
        formPanel.add(createBtn);

        // --- ERROR BAR (Bottom) ---
        createErrorPanel();
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(errorPanel);

        // Wrap in ScrollPane in case screen is small
        JScrollPane scrollPane = new JScrollPane(contentWrapper);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        contentWrapper.add(formPanel);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void performSignup() {
        errorPanel.setVisible(false);

        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());
        String name = nameField.getText().trim();
        String addr = addressField.getText().trim();

        if (user.equals("(+1) 123-456-7890")) user = "";
        if (pass.equals("Password")) pass = "";
        if (name.equals("Full Name")) name = "";
        if (addr.equals("Address")) addr = "";

        if (user.isEmpty() || pass.isEmpty() || name.isEmpty() || addr.isEmpty()) {
            showError("Missing Information");
            return;
        }

        if (!checkPasswordRequirements(pass.toCharArray())) {
            showError("Invalid password");
            return;
        }

        if (phoneExists(user)) {
            showError("Account already exists");
            return;
        }

        writeAccountToFile(user, pass, name, addr);
        JOptionPane.showMessageDialog(this, "Account Created Successfully!");
        Main.showScreen("LOGIN");
    }

    private void togglePaymentPanel() {
        boolean isVisible = paymentDropdownPanel.isVisible();
        paymentDropdownPanel.setVisible(!isVisible);
        togglePaymentBtn.setText(isVisible ? "Add Payment Information  ▼" : "Add Payment Information  ▲");
        this.revalidate();
        this.repaint();
    }

    private void validateCardAndClose() {
        String num = cardNumField.getText();
        String exp = expDateField.getText();
        String cvv = cvvField.getText();

        boolean validNum = num.length() >= 12;
        boolean validExp = exp.contains("/");
        boolean validCvv = cvv.length() >= 3;

        if (validNum && validExp && validCvv) {
            isPaymentValid = true;
            paymentDropdownPanel.setVisible(false);
            togglePaymentBtn.setText("Payment Added");
            togglePaymentBtn.setBackground(Theme.primaryGreen);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Card Details");
        }
    }

    private void createPaymentDropdown() {
        paymentDropdownPanel = new JPanel();
        paymentDropdownPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        paymentDropdownPanel.setBackground(Theme.primaryTan);
        paymentDropdownPanel.setMaximumSize(new Dimension(500, 120));
        paymentDropdownPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        paymentDropdownPanel.setVisible(false);

        // Card Number
        cardNumField = new JTextField("Card Number");
        cardNumField.setPreferredSize(new Dimension(200, 35));
        paymentDropdownPanel.add(cardNumField);

        // CVV
        cvvField = new JTextField("CVV");
        cvvField.setPreferredSize(new Dimension(60, 35));
        paymentDropdownPanel.add(cvvField);

        // Exp date
        expDateField = new JTextField("MM/YY");
        expDateField.setPreferredSize(new Dimension(80, 35));
        paymentDropdownPanel.add(expDateField);

        // Add button
        JButton addCardBtn = new JButton("Add Card");
        addCardBtn.setBackground(Theme.primaryRed);
        addCardBtn.setForeground(Color.WHITE);
        addCardBtn.setOpaque(true);
        addCardBtn.setBorderPainted(false);
        addCardBtn.addActionListener(e -> validateCardAndClose());
        paymentDropdownPanel.add(addCardBtn);
    }

    private JLabel createReqLabel(String text) {
        Image image;
        Image newimg;
        ImageIcon icon;

        image = Assets.xIcon.getImage();
        newimg = image.getScaledInstance(30, 30,  java.awt.Image.SCALE_SMOOTH);
        icon = new ImageIcon(newimg);

        JLabel lbl = new JLabel(text);
        lbl.setIcon(icon);
        lbl.setFont(Theme.CanvaSans.deriveFont(12f));
        lbl.setForeground(Theme.primaryRed); // Red by default
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private void updateReqLabel(JLabel label, boolean passed) {
        Image image;
        Image newimg;
        ImageIcon icon;
        if (passed) {
            image = Assets.checkIcon.getImage();
            newimg = image.getScaledInstance(30, 30,  java.awt.Image.SCALE_SMOOTH);
            icon = new ImageIcon(newimg);

            label.setText(label.getText());
            label.setIcon(icon);
            label.setForeground(Theme.primaryGreen);
        } else {
            image = Assets.xIcon.getImage();
            newimg = image.getScaledInstance(30, 30,  java.awt.Image.SCALE_SMOOTH);
            icon = new ImageIcon(newimg);

            label.setText(label.getText());
            label.setIcon(icon);
            label.setForeground(Theme.primaryRed);
        }
    }

    private boolean checkPasswordRequirements(char[] pass) {
        boolean len = pass.length >= 8 && pass.length <= 20;
        boolean up = false, low = false, num = false, spec = false;

        for (char c : pass) {
            if (Character.isUpperCase(c)) up = true;
            if (Character.isLowerCase(c)) low = true;
            if (Character.isDigit(c)) num = true;
            if (!Character.isLetterOrDigit(c)) spec = true;
        }
        return len && up && low && num && spec;
    }

    private void validatePasswordUI() {
        char[] pass = passwordField.getPassword();
        boolean len = pass.length >= 8 && pass.length <= 20;
        boolean up = false, low = false, num = false, spec = false;

        for (char c : pass) {
            if (Character.isUpperCase(c)) up = true;
            if (Character.isLowerCase(c)) low = true;
            if (Character.isDigit(c)) num = true;
            if (!Character.isLetterOrDigit(c)) spec = true;
        }

        updateReqLabel(passLenLabel, len);
        updateReqLabel(passCaseLabel, up && low);
        updateReqLabel(passNumLabel, num);
        updateReqLabel(passSpecLabel, spec);
    }

    private void showError(String msg) {
        Image image = Assets.errorIcon.getImage();
        Image newimg = image.getScaledInstance(25, 25,  java.awt.Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(newimg);

        errorLabel.setText(msg);
        errorLabel.setIcon(icon);
        errorPanel.setVisible(true);
        this.revalidate();
        this.repaint();
    }

    private void createErrorPanel() {
        errorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        errorPanel.setBackground(Theme.tertiaryRed);
        errorPanel.setBorder(new LineBorder(Theme.secondaryRed, 2));
        errorPanel.setMaximumSize(new Dimension(500, 40));
        errorPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        errorLabel = new JLabel("");
        errorLabel.setForeground(Theme.primaryRed);
        errorLabel.setFont(Theme.CanvaSans.deriveFont(14f));

        errorPanel.add(errorLabel);
        errorPanel.setVisible(false);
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

    private JLabel createLabel(String text) {
        String html = "<html>" + text.replace("*", "<font color='red'>*</font>") + "</html>";
        JLabel label = new JLabel(html);
        label.setFont(Theme.CanvaSans.deriveFont(16f));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createPlaceholderField(String placeholder) {
        JTextField field = new JTextField(placeholder);
        field.setFont(Theme.CanvaSans.deriveFont(16f));
        field.setForeground(Color.GRAY);
        field.setMaximumSize(new Dimension(500, 40));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBorder(new CompoundBorder(new LineBorder(Theme.secondaryTan, 2), new EmptyBorder(5, 10, 5, 10)));

        field.addFocusListener(new FocusListener() {
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        });
        return field;
    }

    private JPasswordField createPlaceholderPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField(placeholder);
        field.setFont(Theme.CanvaSans.deriveFont(16f));
        field.setForeground(Color.GRAY);
        field.setEchoChar((char) 0);
        field.setMaximumSize(new Dimension(500, 40));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBorder(new CompoundBorder(new LineBorder(Theme.secondaryTan, 2), new EmptyBorder(5, 10, 5, 10)));

        field.addFocusListener(new FocusListener() {
            public void focusGained(FocusEvent e) {
                String pass = new String(field.getPassword());
                if (pass.equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•');
                }
            }
            public void focusLost(FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                    field.setEchoChar((char) 0);
                }
            }
        });
        return field;
    }
}