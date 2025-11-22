package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CartPage extends JPanel {

    private JPanel contentPanel;

    public CartPage() {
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

        if (Main.currentOrder == null || Main.currentOrder.getOrderItems().isEmpty()) {
            buildEmptyState();
        } else {
            buildFilledState();
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void buildEmptyState() {
        JPanel emptyPanel = new JPanel();
        emptyPanel.setLayout(new BoxLayout(emptyPanel, BoxLayout.Y_AXIS));
        emptyPanel.setBackground(Color.WHITE);
        emptyPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        emptyPanel.add(Box.createVerticalStrut(100));

        JLabel title = new JLabel("YOUR CART IS EMPTY");
        title.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 32f));
        title.setForeground(Theme.primaryRed);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        emptyPanel.add(title);

        emptyPanel.add(Box.createVerticalStrut(20));

        JLabel subTitle = new JLabel("There are no items in your cart");
        subTitle.setFont(Theme.CanvaSans.deriveFont(18f));
        subTitle.setForeground(Color.BLACK);
        subTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        emptyPanel.add(subTitle);

        emptyPanel.add(Box.createVerticalStrut(40));

        JButton shopBtn = new JButton("CONTINUE SHOPPING");
        shopBtn.setFont(Theme.CanvaSans.deriveFont(16f));
        shopBtn.setForeground(Theme.primaryRed);
        shopBtn.setBackground(Color.WHITE);
        shopBtn.setOpaque(true);
        shopBtn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Theme.primaryRed, 1),
                new EmptyBorder(10, 20, 10, 20)
        ));
        shopBtn.setFocusPainted(false);
        shopBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        shopBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        shopBtn.addActionListener(e -> Main.showScreen("MENU"));

        shopBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                shopBtn.setBackground(Theme.primaryRed);
                shopBtn.setForeground(Color.WHITE);
            }
            public void mouseExited(MouseEvent e) {
                shopBtn.setBackground(Color.WHITE);
                shopBtn.setForeground(Theme.primaryRed);
            }
        });

        emptyPanel.add(shopBtn);
        contentPanel.add(emptyPanel);
    }

    private void buildFilledState() {
        Map<String, java.util.List<MenuItem>> groupedItems = new HashMap<>();
        ArrayList<MenuItem> rawList = Main.currentOrder.getOrderItems();

        for (MenuItem item : rawList) {
            String key = item.getItemName() + "|" + item.getItemDescription();
            groupedItems.putIfAbsent(key, new ArrayList<>());
            groupedItems.get(key).add(item);
        }

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setMaximumSize(new Dimension(800, 60));
        headerPanel.setBorder(new EmptyBorder(20, 20, 10, 20));

        JLabel cartTitle = new JLabel("YOUR CART");
        cartTitle.setFont(Theme.CanvaSansBold.deriveFont(32f));
        cartTitle.setForeground(Theme.primaryRed);

        JLabel itemCount = new JLabel(rawList.size() + " items");
        itemCount.setFont(Theme.CanvaSans.deriveFont(18f));

        headerPanel.add(cartTitle, BorderLayout.WEST);
        headerPanel.add(itemCount, BorderLayout.EAST);

        contentPanel.add(headerPanel);

        JPanel divider = new JPanel();
        divider.setBackground(Theme.primaryRed);
        divider.setMaximumSize(new Dimension(760, 1));
        contentPanel.add(divider);

        JPanel itemsListPanel = new JPanel();
        itemsListPanel.setLayout(new BoxLayout(itemsListPanel, BoxLayout.Y_AXIS));
        itemsListPanel.setBackground(Color.WHITE);

        for (String key : groupedItems.keySet()) {
            java.util.List<MenuItem> group = groupedItems.get(key);
            MenuItem prototype = group.get(0);
            int quantity = group.size();

            itemsListPanel.add(createCartRow(prototype, quantity));

            JPanel lightDiv = new JPanel();
            lightDiv.setBackground(Theme.primaryTan);
            lightDiv.setMaximumSize(new Dimension(760, 1));
            itemsListPanel.add(lightDiv);
        }

        contentPanel.add(itemsListPanel);

        JPanel subtotalWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        subtotalWrapper.setBackground(Color.WHITE);
        subtotalWrapper.add(createSubtotalBox(Main.currentOrder.getOrderPrice()));
        contentPanel.add(subtotalWrapper);

        contentPanel.add(Box.createVerticalStrut(30));

        JLabel recTitle = new JLabel("Customers also bought");
        recTitle.setFont(Theme.CanvaSansBold.deriveFont(24f));
        recTitle.setForeground(Theme.primaryRed);
        recTitle.setBorder(new EmptyBorder(0, 20, 10, 0));
        recTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel recTitleWrap = new JPanel(new FlowLayout(FlowLayout.LEFT));
        recTitleWrap.setBackground(Color.WHITE);
        recTitleWrap.add(recTitle);
        contentPanel.add(recTitleWrap);

        JPanel recGrid = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        recGrid.setBackground(Theme.primaryTan);
        recGrid.setBorder(new EmptyBorder(20, 20, 20, 20));

        recGrid.add(createRecPanel("Marinara", "$1.00", Assets.marinaraIcon));
        recGrid.add(createRecPanel("Cookie", "$3.00", Assets.cookieIcon));

        contentPanel.add(recGrid);
    }

    private JPanel createCartRow(MenuItem item, int qty) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(Color.WHITE);
        row.setMaximumSize(new Dimension(800, 120));
        row.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel imgLabel = new JLabel();

        ImageIcon icon = getIconForName(item.getItemName());

        if(icon != null) {
            Image i = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(i));
        }
        row.add(imgLabel, BorderLayout.WEST);

        JPanel centerInfo = new JPanel();
        centerInfo.setLayout(new BoxLayout(centerInfo, BoxLayout.Y_AXIS));
        centerInfo.setBackground(Color.WHITE);
        centerInfo.setBorder(new EmptyBorder(0, 20, 0, 0));

        JLabel nameLbl = new JLabel(item.getItemName());
        nameLbl.setFont(Theme.CanvaSans.deriveFont(20f));

        JLabel descLbl = new JLabel("<html><div style='width:200px'>" + item.getItemDescription() + "</div></html>");
        descLbl.setFont(Theme.CanvaSans.deriveFont(12f));
        descLbl.setForeground(Color.GRAY);

        JPanel qtyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        qtyPanel.setBackground(Color.WHITE);

        JButton minusBtn = createQtyBtn("-");
        JLabel qtyLbl = new JLabel("  " + qty + "  ");
        qtyLbl.setFont(Theme.CanvaSans.deriveFont(16f));
        qtyLbl.setBorder(new LineBorder(Theme.primaryRed, 1));
        JButton plusBtn = createQtyBtn("+");

        minusBtn.addActionListener(e -> {
            Main.currentOrder.removeItem(item);
            refresh();
        });
        plusBtn.addActionListener(e -> {
            Main.currentOrder.addItem(item);
            refresh();
        });

        qtyPanel.add(minusBtn);
        qtyPanel.add(qtyLbl);
        qtyPanel.add(plusBtn);

        JLabel removeLbl = new JLabel("<html><u>Remove</u></html>");
        removeLbl.setForeground(Theme.primaryRed);
        removeLbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        removeLbl.setFont(Theme.CanvaSans.deriveFont(12f));
        removeLbl.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                ArrayList<MenuItem> toRemove = new ArrayList<>();
                for(MenuItem m : Main.currentOrder.getOrderItems()) {
                    if(m.getItemName().equals(item.getItemName()) &&
                            m.getItemDescription().equals(item.getItemDescription())) {
                        toRemove.add(m);
                    }
                }
                for(MenuItem m : toRemove) Main.currentOrder.removeItem(m);
                refresh();
            }
        });

        centerInfo.add(nameLbl);
        centerInfo.add(descLbl);
        centerInfo.add(qtyPanel);
        centerInfo.add(removeLbl);

        row.add(centerInfo, BorderLayout.CENTER);

        double totalForGroup = item.getItemPrice() * qty;
        JLabel priceLbl = new JLabel(String.format("$%.2f", totalForGroup));
        priceLbl.setFont(Theme.CanvaSans.deriveFont(20f));
        priceLbl.setVerticalAlignment(SwingConstants.TOP);
        row.add(priceLbl, BorderLayout.EAST);

        return row;
    }

    private JButton createQtyBtn(String text) {
        JButton btn = new JButton(text);
        btn.setForeground(Theme.primaryRed);
        btn.setBackground(Color.WHITE);
        btn.setBorder(new LineBorder(Theme.primaryRed, 1));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(30, 25));
        return btn;
    }

    private JPanel createSubtotalBox(double subtotal) {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Theme.primaryTan);
        box.setBorder(new EmptyBorder(20, 20, 20, 20));
        box.setPreferredSize(new Dimension(300, 150));

        JPanel textRow = new JPanel(new BorderLayout());
        textRow.setBackground(Theme.primaryTan);

        JLabel lbl = new JLabel("Subtotal");
        lbl.setFont(Theme.CanvaSans.deriveFont(18f));
        lbl.setForeground(Theme.primaryRed);

        JLabel price = new JLabel(String.format("$%.2f USD", subtotal));
        price.setFont(Theme.CanvaSansBold.deriveFont(18f));
        price.setForeground(Theme.primaryRed);

        textRow.add(lbl, BorderLayout.WEST);
        textRow.add(price, BorderLayout.EAST);

        JLabel note = new JLabel("Taxes and shipping calculated at checkout");
        note.setFont(Theme.CanvaSans.deriveFont(10f));
        note.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton checkoutBtn = new JButton("CHECKOUT");
        checkoutBtn.setBackground(Theme.primaryRed);
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setOpaque(true);
        checkoutBtn.setBorderPainted(false);
        checkoutBtn.setFont(Theme.CanvaSansBold.deriveFont(16f));
        checkoutBtn.setMaximumSize(new Dimension(260, 40));
        checkoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        checkoutBtn.addActionListener(e -> {Main.showScreen("REVIEW");});

        box.add(textRow);
        box.add(Box.createVerticalStrut(5));
        box.add(note);
        box.add(Box.createVerticalStrut(15));
        box.add(checkoutBtn);

        return box;
    }

    private JPanel createRecPanel(String name, String price, ImageIcon icon) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(280, 80));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        if(icon != null) {
            Image i = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            JLabel ic = new JLabel(new ImageIcon(i));
            panel.add(ic, BorderLayout.WEST);
        }

        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setBackground(Color.WHITE);
        info.setBorder(new EmptyBorder(0, 10, 0, 0));

        JLabel n = new JLabel(name);
        n.setFont(Theme.CanvaSans.deriveFont(14f));
        n.setForeground(Theme.primaryRed);

        JLabel p = new JLabel(price);
        p.setFont(Theme.CanvaSans.deriveFont(12f));
        p.setForeground(Theme.primaryRed);

        info.add(n);
        info.add(p);
        panel.add(info, BorderLayout.CENTER);

        JButton addBtn = new JButton("ADD TO CART");
        addBtn.setForeground(Theme.primaryRed);
        addBtn.setBackground(Color.WHITE);
        addBtn.setBorder(new LineBorder(Theme.primaryRed, 1));
        addBtn.setPreferredSize(new Dimension(100, 30));

        addBtn.addActionListener(e -> {
            double val = Double.parseDouble(price.replace("$", ""));
            MenuItem m = new MenuItem(name, "Quick add item", "Side", null, true, val, "");
            if(Main.currentOrder == null) Main.currentOrder = new Order("New", "Guest");
            Main.currentOrder.addItem(m);
            refresh();
        });

        panel.add(addBtn, BorderLayout.EAST);
        return panel;
    }

    private ImageIcon getIconForName(String name) {
        switch (name) {
            // Pizza (Custom)
            case "Build Your Own Pizza": return Assets.cheesePizzaIcon;

            // Drinks
            case "Coke": return Assets.cokeIcon;
            case "Diet Coke": return Assets.dietCokeIcon;
            case "Sprite": return Assets.spriteIcon;
            case "Sweet Tea": return Assets.teaIcon;
            case "Water": return Assets.waterIcon;

            // Sides
            case "Hot Wings": return Assets.wingsIcon;
            case "Meatballs": return Assets.meatballsIcon;
            case "Club Sub": return Assets.subIcon;
            case "Veg Calzone": return Assets.calzoneIcon;
            case "Greek Salad": return Assets.saladIcon;

            // Desserts
            case "Brownie": return Assets.brownieIcon;
            case "Cookie": return Assets.cookieIcon;
            case "Ground Beef": return Assets.groundBeefIcon;
            case "Donut": return Assets.donutIcon;
            case "Cinnaroll": return Assets.cinnarollIcon;

            // Sauces
            case "Marinara": return Assets.marinaraIcon;
            case "Alfredo": return Assets.alfredoIcon;

            default: return Assets.cheesePizzaIcon;
        }
    }
}