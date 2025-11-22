package src;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class LoginPage extends JPanel {

    private int failedAttempts = 0;
    private final File databaseFile = new File("database/accounts.txt");

    private JPanel errorPanel;
    private JLabel errorLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginPage() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        add(Main.bannerPanel(), BorderLayout.NORTH);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(400, 500));

        JLabel titleLabel = new JLabel("Log In");
        titleLabel.setFont(Theme.CanvaSansBold.deriveFont(32f));
        titleLabel.setForeground(Theme.primaryRed);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(titleLabel);

        JLabel subTitleLabel = new JLabel("<html>New to Mom's and Pop's? <font color='#F05B48'><u>Sign Up</u></font></html>");
        subTitleLabel.setFont(Theme.CanvaSans.deriveFont(16f));
        subTitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        subTitleLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        subTitleLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                Main.showScreen("SIGNUP");
            }
        });
        formPanel.add(subTitleLabel);

        // Divider
        formPanel.add(Box.createVerticalStrut(10));
        JPanel divider = new JPanel();
        divider.setBackground(Theme.primaryRed);
        divider.setMaximumSize(new Dimension(500, 2));
        divider.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(divider);
        formPanel.add(Box.createVerticalStrut(30));

        createErrorPanel();
        formPanel.add(errorPanel);
        formPanel.add(Box.createVerticalStrut(20));

        // Username
        formPanel.add(createLabel("Username*"));
        JTextField usernameField = createPlaceholderField("Username");
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(20));

        // Password
        formPanel.add(createLabel("Password*"));
        JPasswordField passwordField = createPlaceholderPasswordField("Password");
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(40));

        // Login button
        JButton loginBtn = new JButton("Log In");
        loginBtn.setFont(Theme.CanvaSansBold.deriveFont(20f));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setBackground(Theme.primaryRed);
        loginBtn.setOpaque(true);
        loginBtn.setBorderPainted(false);
        loginBtn.setFocusPainted(false);
        loginBtn.setMaximumSize(new Dimension(500, 50));
        loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(Theme.secondaryRed);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(Theme.primaryRed);
            }
        });

        loginBtn.addActionListener(e -> performLogin(usernameField, passwordField));

        formPanel.add(loginBtn);
        centerWrapper.add(formPanel);

        JScrollPane scrollPane = new JScrollPane(centerWrapper);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void    performLogin(JTextField usernameField, JPasswordField passwordField) {
        if (failedAttempts >= 3) {
            showErrorState(true);
            return;
        }

        String user = usernameField.getText();
        if(user.equals("Username")) user = "";

        String pass = new String(passwordField.getPassword());
        if(pass.equals("Password")) pass = "";

        if (validateLogin(user, pass)) {
            errorPanel.setVisible(false);
            failedAttempts = 0;

            Customer customer = AccountDatabase.loadAccount(user);

            Main.currentUser = customer;

            Main.currentOrder = new Order("In Progress", customer.getName());

            System.out.println("Logged in as: " + customer.getName());

            Main.showScreen("MENU");
        }
        else {
            failedAttempts++;

            if (failedAttempts >= 3) {
                showErrorState(true);
            } else {
                showErrorState(false);
            }
        }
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
        return false;
    }

    private void createErrorPanel() {
        errorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        errorPanel.setBackground(Theme.tertiaryRed);
        errorPanel.setBorder(new LineBorder(Theme.secondaryRed, 2));
        errorPanel.setMaximumSize(new Dimension(500, 45));
        errorPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        errorLabel = new JLabel();
        errorLabel.setFont(Theme.CanvaSans.deriveFont(14f));
        errorLabel.setForeground(Theme.primaryRed);

        errorPanel.add(errorLabel);
        errorPanel.setVisible(false);
    }

    private void showErrorState(boolean isLockout) {
        errorPanel.setVisible(true);

        Image image;
        Image newimg;
        ImageIcon icon;
        if (isLockout) {
            image = Assets.errorIcon.getImage();
            newimg = image.getScaledInstance(30, 30,  java.awt.Image.SCALE_SMOOTH);
            icon = new ImageIcon(newimg);

            errorLabel.setText("Too many failed attempts, please try again later");
            errorLabel.setIcon(icon);
        } else {
            image = Assets.xIcon.getImage();
            newimg = image.getScaledInstance(35, 35,  java.awt.Image.SCALE_SMOOTH);
            icon = new ImageIcon(newimg);

            errorLabel.setText("Incorrect username or password");
            errorLabel.setIcon(icon);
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

        field.setBorder(new CompoundBorder(
                new LineBorder(Theme.secondaryTan, 2),
                new EmptyBorder(5, 10, 5, 10)));

        field.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }
            @Override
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

        field.setBorder(new CompoundBorder(
                new LineBorder(Theme.secondaryTan, 2),
                new EmptyBorder(5, 10, 5, 10)));

        field.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                String pass = new String(field.getPassword());
                if (pass.equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•');
                }
            }
            @Override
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