import javax.swing.*;
import java.awt.*;

private static JFrame frame;
private static CardLayout cardLayout;
private static JPanel mainPanel;

public static void main(String[] args) {
    frame = new JFrame("Mom & Pop's");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(850, 1200);

    cardLayout = new CardLayout();
    mainPanel = new JPanel(cardLayout);

    mainPanel.add(new MenuPage(), "MENU");

    frame.add(mainPanel);
    frame.setVisible(true);

    // First screen shown
    showScreen("MENU");
}

public static void showScreen(String screenName) {
    cardLayout.show(mainPanel, screenName);
}