package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ReviewOrderPage extends JPanel {

    private JPanel contentPanel;

    private String selectedPaymentMethod = "None";
    private boolean cardInfoSaved = false;

    private JPanel cardFormPanel;
    private JButton cashBtn, creditBtn, addCardBtn;
    private JPanel errorPanel;
    private JLabel errorLabel;

    private JTextField cardNumField, cvvField, expField;

    public ReviewOrderPage() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        add(Main.bannerPanel(), BorderLayout.NORTH);

        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void refresh() {
        contentPanel.removeAll();

        selectedPaymentMethod = "None";
        cardInfoSaved = false;

        buildUI();

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void buildUI() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(Color.WHITE);
        container.setBorder(new EmptyBorder(20, 40, 20, 40));
        container.setAlignmentX(Component.CENTER_ALIGNMENT);
        container.setMaximumSize(new Dimension(800, 1200));

        // Title
        JLabel title = new JLabel("REVIEW ORDER");
        title.setFont(Theme.CanvaSansBold.deriveFont(32f));
        title.setForeground(Theme.primaryRed);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        container.add(title);

        // Divider
        JPanel div = new JPanel();
        div.setBackground(Theme.primaryRed);
        div.setMaximumSize(new Dimension(800, 2));
        div.setAlignmentX(Component.LEFT_ALIGNMENT);
        container.add(Box.createVerticalStrut(10));
        container.add(div);
        container.add(Box.createVerticalStrut(20));

        JPanel splitPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        splitPanel.setBackground(Color.WHITE);
        splitPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel leftCol = new JPanel();
        leftCol.setLayout(new BoxLayout(leftCol, BoxLayout.Y_AXIS));
        leftCol.setBackground(Color.WHITE);

        leftCol.add(createOrderSummary());
        leftCol.add(Box.createVerticalStrut(30));
        leftCol.add(createPaymentSection());

        JPanel rightCol = new JPanel();
        rightCol.setLayout(new BoxLayout(rightCol, BoxLayout.Y_AXIS));
        rightCol.setBackground(Color.WHITE);

        rightCol.add(createBackToCartBox());
        rightCol.add(Box.createVerticalStrut(20));

        cardFormPanel = createCardForm();
        cardFormPanel.setVisible(false);
        rightCol.add(cardFormPanel);

        splitPanel.add(leftCol);
        splitPanel.add(rightCol);

        container.add(splitPanel);

        container.add(Box.createVerticalStrut(30));

        // Order button
        JButton placeOrderBtn = new JButton("PLACE ORDER");
        placeOrderBtn.setFont(Theme.CanvaSansBold.deriveFont(20f));
        placeOrderBtn.setForeground(Color.WHITE);
        placeOrderBtn.setBackground(Theme.primaryRed);
        placeOrderBtn.setOpaque(true);
        placeOrderBtn.setBorderPainted(false);
        placeOrderBtn.setMaximumSize(new Dimension(300, 50));
        placeOrderBtn.setAlignmentX(Component.LEFT_ALIGNMENT);

        placeOrderBtn.addActionListener(e -> handlePlaceOrder());

        container.add(createErrorPanel());
        container.add(Box.createVerticalStrut(10));
        container.add(placeOrderBtn);

        contentPanel.add(container);
    }

    private JPanel createOrderSummary() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        if (Main.currentOrder != null) {
            Map<String, java.util.List<MenuItem>> grouped = new HashMap<>();
            for (MenuItem item : Main.currentOrder.getOrderItems()) {
                String key = item.getItemName();
                grouped.putIfAbsent(key, new ArrayList<>());
                grouped.get(key).add(item);
            }

            for (String key : grouped.keySet()) {
                java.util.List<MenuItem> group = grouped.get(key);
                int qty = group.size();
                double price = group.get(0).getItemPrice() * qty;

                JPanel row = new JPanel(new BorderLayout());
                row.setBackground(Color.WHITE);
                row.setMaximumSize(new Dimension(400, 30));

                JLabel leftText = new JLabel(qty + "x   " + key);
                leftText.setFont(Theme.CanvaSans.deriveFont(14f));
                leftText.setForeground(Theme.primaryRed);

                JLabel rightText = new JLabel(String.format("$%.2f USD", price));
                rightText.setFont(Theme.CanvaSans.deriveFont(14f));
                rightText.setForeground(Theme.primaryRed);

                row.add(leftText, BorderLayout.WEST);
                row.add(rightText, BorderLayout.EAST);

                panel.add(row);
                panel.add(Box.createVerticalStrut(10));
            }
        }

        // Divider
        JPanel div = new JPanel();
        div.setBackground(Theme.primaryRed);
        div.setMaximumSize(new Dimension(400, 2));
        div.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(Box.createVerticalStrut(10));
        panel.add(div);

        return panel;
    }

    private JPanel createPaymentSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Theme.primaryTan); // Tan box background
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(400, 200));

        JLabel title = new JLabel("Payment");
        title.setFont(Theme.CanvaSansBold.deriveFont(24f));
        title.setForeground(Theme.primaryRed);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBackground(Color.WHITE);
        wrapper.setAlignmentX(Component.LEFT_ALIGNMENT);
        wrapper.add(title);
        wrapper.add(Box.createVerticalStrut(10));

        cashBtn = createPaymentBtn("Cash");
        creditBtn = createPaymentBtn("Credit Card");
        addCardBtn = createPaymentBtn("Add/Change Card");
        addCardBtn.setBackground(Theme.secondaryTan);

        cashBtn.addActionListener(e -> selectPayment("Cash"));
        creditBtn.addActionListener(e -> selectPayment("Card"));
        addCardBtn.addActionListener(e -> {
            selectPayment("Card");
            cardFormPanel.setVisible(true);
        });

        panel.add(cashBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(creditBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(addCardBtn);

        wrapper.add(panel);
        return wrapper;
    }

    private JButton createPaymentBtn(String text) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.CanvaSans.deriveFont(16f));
        btn.setForeground(Color.WHITE);
        btn.setBackground(Theme.primaryRed);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setMaximumSize(new Dimension(350, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    private void selectPayment(String method) {
        selectedPaymentMethod = method;
        errorPanel.setVisible(false);

        if (method.equals("Cash")) {
            cashBtn.setBackground(Theme.primaryRed.darker());
            creditBtn.setBackground(Theme.primaryRed);
            cardFormPanel.setVisible(false);
        } else {
            cashBtn.setBackground(Theme.primaryRed);
            creditBtn.setBackground(Theme.primaryRed.darker());
        }
    }

    private JPanel createBackToCartBox() {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Theme.primaryTan);
        box.setBorder(new EmptyBorder(20, 20, 20, 20));
        box.setMaximumSize(new Dimension(300, 120));
        box.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lbl = new JLabel("Not finished?");
        lbl.setFont(Theme.CanvaSansBold.deriveFont(20f));
        lbl.setForeground(Theme.primaryRed);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton backBtn = new JButton("Back to Cart");
        backBtn.setBackground(Theme.primaryRed);
        backBtn.setForeground(Color.WHITE);
        backBtn.setOpaque(true);
        backBtn.setBorderPainted(false);
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> Main.showScreen("CART"));

        box.add(lbl);
        box.add(Box.createVerticalStrut(10));
        box.add(backBtn);

        return box;
    }

    private JPanel createCardForm() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Theme.primaryTan);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setMaximumSize(new Dimension(300, 250));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        cardNumField = createField("Card Number");
        cvvField = createField("CVV");
        expField = createField("Expiration Date");

        JButton confirmBtn = new JButton("Confirm");
        confirmBtn.setBackground(Theme.primaryRed);
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setOpaque(true);
        confirmBtn.setBorderPainted(false);
        confirmBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        confirmBtn.addActionListener(e -> {
            if (cardNumField.getText().length() >= 12 && !cvvField.getText().isEmpty()) {
                cardInfoSaved = true;
                cardFormPanel.setVisible(false);

                Image image = Assets.checkIcon.getImage();
                Image newimg = image.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH);
                ImageIcon check = new ImageIcon(newimg);

                addCardBtn.setIcon(check);
                addCardBtn.setText("Card Saved");
            } else {
                showError("Invalid Card Details");
            }
        });

        panel.add(cardNumField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(cvvField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(expField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(confirmBtn);

        return panel;
    }

    private JTextField createField(String placeholder) {
        JTextField field = new JTextField(placeholder);
        field.setMaximumSize(new Dimension(280, 35));
        field.setBorder(BorderFactory.createLineBorder(Theme.secondaryTan));
        return field;
    }

    private void handlePlaceOrder() {
        errorPanel.setVisible(false);

        if (Main.currentOrder == null || Main.currentOrder.getOrderItems().isEmpty()) {
            showError("Cart is empty!");
            return;
        }

        if (selectedPaymentMethod.equals("None")) {
            showError("Please select a payment method");
            return;
        }

        if (selectedPaymentMethod.equals("Card") && !cardInfoSaved) {
            showError("Please enter card details");
            return;
        }

        Main.showScreen("RECEIPT");
    }

    private JPanel createErrorPanel() {
        errorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        errorPanel.setBackground(Theme.tertiaryRed);
        errorPanel.setBorder(new LineBorder(Theme.secondaryRed));
        errorPanel.setMaximumSize(new Dimension(300, 40));
        errorPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        errorPanel.setVisible(false);

        errorLabel = new JLabel("Error");
        errorLabel.setForeground(Theme.primaryRed);
        errorPanel.add(errorLabel);
        return errorPanel;
    }

    private void showError(String msg) {
        errorLabel.setText(msg);
        errorPanel.setVisible(true);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
}