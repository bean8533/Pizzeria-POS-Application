package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class HomePage extends JPanel {

    public HomePage() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        add(Main.bannerPanel(), BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);

        contentPanel.add(Box.createVerticalStrut(30));
        JLabel welcomeLbl = new JLabel("Welcome to");
        welcomeLbl.setFont(Theme.Plantin.deriveFont(Font.PLAIN, 80));
        welcomeLbl.setForeground(Theme.primaryRed);
        welcomeLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(welcomeLbl);

        JLabel logoLabel = new JLabel();
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        if (Assets.logo != null) {
            Image img = Assets.logo.getImage().getScaledInstance(350, 200, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(img));
        }
        contentPanel.add(logoLabel);

        contentPanel.add(Box.createVerticalStrut(20));
        JLabel subText = new JLabel("Log in to begin your order");
        subText.setFont(Theme.CanvaSans.deriveFont(16f));
        subText.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(subText);

        contentPanel.add(Box.createVerticalStrut(20));

        JButton loginBtn = createHomeButton("Log in");
        loginBtn.addActionListener(e -> Main.showScreen("LOGIN"));
        contentPanel.add(loginBtn);

        contentPanel.add(Box.createVerticalStrut(15));

        JButton menuBtn = createHomeButton("Menu");
        menuBtn.addActionListener(e -> Main.showScreen("MENU"));
        contentPanel.add(menuBtn);

        contentPanel.add(Box.createVerticalStrut(50));

        JPanel infoContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        infoContainer.setBackground(Color.WHITE);
        infoContainer.setMaximumSize(new Dimension(1000, 200));

        infoContainer.add(createInfoBox(
                "Contact Us",
                "<html>680 Arntson Rd, Suite 161<br>Marietta, ga 30060<br>770 555-1212</html>"
        ));

        infoContainer.add(createInfoBox(
                "Operating Hours",
                "<html>Mon-Thur. 9am-11pm<br>Fri-Sat. 11am-12am</html>"
        ));

        contentPanel.add(infoContainer);
        contentPanel.add(Box.createVerticalStrut(30));

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private JButton createHomeButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.CanvaSansBold.deriveFont(20f));
        btn.setForeground(Color.WHITE);
        btn.setBackground(Theme.primaryRed);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(200, 50));
        btn.setPreferredSize(new Dimension(200, 50));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(Theme.secondaryRed); }
            public void mouseExited(MouseEvent e) { btn.setBackground(Theme.primaryRed); }
        });
        return btn;
    }

    private JPanel createInfoBox(String title, String content) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Theme.primaryTan);
        panel.setPreferredSize(new Dimension(250, 150));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(Theme.CanvaSans.deriveFont(18f));
        titleLbl.setForeground(Theme.primaryRed);
        titleLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(titleLbl);

        // Divider
        JPanel div = new JPanel();
        div.setBackground(Theme.primaryRed);
        div.setMaximumSize(new Dimension(300, 2));
        div.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(Box.createVerticalStrut(5));
        panel.add(div);

        JLabel contentLbl = new JLabel(content);
        contentLbl.setFont(Theme.CanvaSans.deriveFont(14f));
        contentLbl.setForeground(Theme.primaryRed);
        contentLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(contentLbl);

        return panel;
    }
}