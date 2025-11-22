package src;

import javax.swing.*;
import java.awt.*;



public class Main {

    private static JFrame frame;
    private static CardLayout cardLayout;
    private static JPanel mainPanel;

    public static Customer currentUser = null;
    public static Order currentOrder = null;

    public static CartPage cartPage;
    public static ReviewOrderPage reviewPage;
    public static ReceiptPage receiptPage;

    public static void main(String[] args) {
        frame = new JFrame("Mom & Pop's");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 1200);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new HomePage(), "HOME");
        mainPanel.add(new MenuPage(), "MENU");
        mainPanel.add(new LoginPage(), "LOGIN");
        mainPanel.add(new SignupPage(), "SIGNUP");
        mainPanel.add(new TrackOrderPage(), "TRACK");

        cartPage = new CartPage();
        mainPanel.add(cartPage, "CART");

        reviewPage = new ReviewOrderPage();
        mainPanel.add(reviewPage, "REVIEW");

        receiptPage = new ReceiptPage();
        mainPanel.add(receiptPage, "RECEIPT");

        frame.add(mainPanel);
        frame.setResizable(false);
        frame.setVisible(true);

        // First screen shown
        showScreen("HOME");
    }

    public static void showScreen(String screenName) {
        if(screenName.equals("CART") && (cartPage != null)) cartPage.refresh();
        if(screenName.equals("REVIEW") && (reviewPage != null)) reviewPage.refresh();
        if(screenName.equals("RECEIPT") && (receiptPage != null)) receiptPage.refresh();

        cardLayout.show(mainPanel, screenName);
    }

    public static JPanel bannerPanel() {
        JPanel bannerPanel = new JPanel();

        bannerPanel.setBackground(Theme.primaryTan);
        bannerPanel.setLayout(new BorderLayout());
        bannerPanel.setPreferredSize(new Dimension(0, 120));

        // Logo
        JLabel logoLabel = new JLabel();
        Image image = Assets.logo.getImage();
        Image newimg = image.getScaledInstance(192, 108,  java.awt.Image.SCALE_SMOOTH);
        ImageIcon logo = new ImageIcon(newimg);

        logoLabel.setIcon(logo);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bannerPanel.add(logoLabel, BorderLayout.CENTER);

        // Cart
        JLabel cartLabel = new JLabel();
        image = Assets.cartIcon.getImage();
        newimg = image.getScaledInstance(119, 72,  java.awt.Image.SCALE_SMOOTH);
        ImageIcon cartIcon = new ImageIcon(newimg);

        cartLabel.setIcon(cartIcon);
        cartLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        bannerPanel.add(cartLabel, BorderLayout.EAST);

        cartLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showScreen("CART");
                showScreen("CART");
            }
        });

        // Home
        JLabel homeLabel = new JLabel();
        image = Assets.homeIcon.getImage();
        newimg = image.getScaledInstance(72, 72,  java.awt.Image.SCALE_SMOOTH);
        ImageIcon homeIcon = new ImageIcon(newimg);

        homeLabel.setIcon(homeIcon);
        homeLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        bannerPanel.add(homeLabel, BorderLayout.WEST);

        homeLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showScreen("HOME");
            }
        });

        return bannerPanel;
    }
}