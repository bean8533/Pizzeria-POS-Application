package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UIBuilder {
    public static JPanel createItemPanel(String name, String price, ImageIcon icon, Font font, ActionListener onAddClick) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(0, 10));
        panel.setBackground(Theme.primaryTan);
        panel.setPreferredSize(new Dimension(180, 240));

        JPanel imageCard = new JPanel(new BorderLayout());
        imageCard.setBackground(Color.WHITE);
        imageCard.setBorder(BorderFactory.createLineBorder(Color.WHITE, 5));

        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(160, 160, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(scaledImg));
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);

        imageCard.add(imgLabel, BorderLayout.CENTER);
        panel.add(imageCard, BorderLayout.CENTER);

        // Under image
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Theme.primaryTan);
        bottomPanel.setPreferredSize(new Dimension(180, 50));

        // Text
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(Theme.primaryTan);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(font.deriveFont(Font.BOLD, 18f));

        JLabel priceLabel = new JLabel(price);
        priceLabel.setFont(font.deriveFont(Font.PLAIN, 14f));

        textPanel.add(nameLabel);
        textPanel.add(priceLabel);

        bottomPanel.add(textPanel, BorderLayout.CENTER);

        // Add button
        JLabel plusBtn = new JLabel("+", SwingConstants.CENTER);
        plusBtn.setFont(font.deriveFont(Font.BOLD, 24f));
        plusBtn.setForeground(Theme.primaryRed);
        plusBtn.setPreferredSize(new Dimension(40, 40));
        plusBtn.setBackground(Theme.primaryTan);
        plusBtn.setOpaque(true);
        plusBtn.setBorder(BorderFactory.createLineBorder(Theme.primaryRed, 3, true));

        plusBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (onAddClick != null) {
                    onAddClick.actionPerformed(null);
                }
            }

            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                plusBtn.setBackground(Theme.tertiaryRed);
            }
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                plusBtn.setBackground(Theme.primaryTan);
            }
        });

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 5));
        btnWrapper.setBackground(Theme.primaryTan);
        btnWrapper.add(plusBtn);

        bottomPanel.add(btnWrapper, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    public static ImageIcon resizeIcon(ImageIcon icon, int size) {
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(size, size, java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newImg);
    }

    public static JPanel createSeparator() {
        JPanel line = new JPanel();
        line.setBackground(Theme.primaryRed);
        line.setPreferredSize(new Dimension(2, 80));
        return line;
    }
}
