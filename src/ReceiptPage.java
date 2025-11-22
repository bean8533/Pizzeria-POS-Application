package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ReceiptPage extends JPanel {

    private JPanel contentPanel;

    public ReceiptPage() {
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
        buildUI();
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void buildUI() {
        if (Main.currentOrder == null) {
            return;
        }

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(Color.WHITE);
        container.setAlignmentX(Component.CENTER_ALIGNMENT);
        container.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Thanks for your order!");
        title.setFont(Theme.CanvaSansBold.deriveFont(32f));
        title.setForeground(Theme.primaryRed);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Here’s your receipt");
        subtitle.setFont(Theme.CanvaSansBold.deriveFont(32f));
        subtitle.setForeground(Theme.primaryRed);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        container.add(title);
        container.add(subtitle);
        container.add(Box.createVerticalStrut(30));

        JPanel receiptBox = new JPanel();
        receiptBox.setLayout(new BoxLayout(receiptBox, BoxLayout.Y_AXIS));
        receiptBox.setBackground(Theme.primaryTan);
        receiptBox.setBorder(new EmptyBorder(20, 40, 20, 40));
        receiptBox.setMaximumSize(new Dimension(500, 1000)); // Limit width
        receiptBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel itemsTitle = new JLabel("Items");
        itemsTitle.setFont(Theme.CanvaSans.deriveFont(18f));
        itemsTitle.setForeground(Theme.primaryRed);
        itemsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        receiptBox.add(itemsTitle);
        receiptBox.add(Box.createVerticalStrut(10));

        double subtotal = 0;
        Map<String, Integer> qtyMap = new HashMap<>();
        Map<String, Double> priceMap = new HashMap<>();

        for (MenuItem item : Main.currentOrder.getOrderItems()) {
            String key = item.getItemName();
            qtyMap.put(key, qtyMap.getOrDefault(key, 0) + 1);
            priceMap.put(key, item.getItemPrice());
            subtotal += item.getItemPrice();
        }

        for (String name : qtyMap.keySet()) {
            int qty = qtyMap.get(name);
            double itemTotal = priceMap.get(name) * qty;
            receiptBox.add(createRow(qty + "x " + name, String.format("$%.2f USD", itemTotal)));
            receiptBox.add(Box.createVerticalStrut(5));
        }

        receiptBox.add(Box.createVerticalStrut(10));
        receiptBox.add(createDivider());
        receiptBox.add(Box.createVerticalStrut(10));

        double tax = subtotal * 0.10;
        receiptBox.add(createRow("Tax", String.format("$%.2f USD", tax)));

        receiptBox.add(Box.createVerticalStrut(10));
        receiptBox.add(createDivider());
        receiptBox.add(Box.createVerticalStrut(10));

        JLabel totalTitle = new JLabel("Total Amount");
        totalTitle.setFont(Theme.CanvaSans.deriveFont(18f));
        totalTitle.setForeground(Theme.primaryRed);
        totalTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        receiptBox.add(totalTitle);
        receiptBox.add(Box.createVerticalStrut(5));

        double total = subtotal + tax;
        JPanel totalRow = createRow("Total", String.format("$%.2f USD", total));
        receiptBox.add(totalRow);

        container.add(receiptBox);
        container.add(Box.createVerticalStrut(40));

        JButton trackBtn = new JButton("Track Order");
        trackBtn.setFont(Theme.CanvaSansBold.deriveFont(24f));
        trackBtn.setForeground(Color.WHITE);
        trackBtn.setBackground(Theme.primaryRed);
        trackBtn.setOpaque(true);
        trackBtn.setBorderPainted(false);
        trackBtn.setFocusPainted(false);
        trackBtn.setMaximumSize(new Dimension(300, 60));
        trackBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        trackBtn.addActionListener(e -> {

            Main.showScreen("TRACK");
        });

        container.add(trackBtn);
        contentPanel.add(container);
    }

    private JPanel createRow(String leftText, String rightText) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Theme.primaryTan);
        panel.setMaximumSize(new Dimension(1000, 30));

        JLabel left = new JLabel(leftText);
        left.setFont(Theme.CanvaSans.deriveFont(16f));
        left.setForeground(Theme.primaryRed);

        JLabel right = new JLabel(rightText);
        right.setFont(Theme.CanvaSans.deriveFont(16f));
        right.setForeground(Theme.primaryRed);

        panel.add(left, BorderLayout.WEST);
        panel.add(right, BorderLayout.EAST);
        return panel;
    }

    private JPanel createDivider() {
        JPanel p = new JPanel();
        p.setBackground(Theme.primaryRed);
        p.setMaximumSize(new Dimension(1000, 2));
        return p;
    }
}