package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class TrackOrderPage extends JPanel {

    public TrackOrderPage() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        add(Main.bannerPanel(), BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("ESTIMATED DELIVERY: ___");
        title.setFont(Theme.CanvaSansBold.deriveFont(32f));
        title.setForeground(Theme.primaryRed);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(title);

        contentPanel.add(Box.createVerticalStrut(40));

        TrackingPanel trackPanel = new TrackingPanel();
        trackPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(trackPanel);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.add(contentPanel, BorderLayout.CENTER);
    }

    private static class TrackingPanel extends JPanel {

        private final String[] steps = {
                "ORDER PLACED",
                "BAKING",
                "BOXING",
                "DELIVERING",
                "DELIVERED"
        };

        private final int currentStep = 0;
        private final int rowHeight = 90;
        private final int barWidth = 50;
        private final int barX = 10;
        private final int circleSize = 40;
        private final int textX = 100;

        public TrackingPanel() {
            this.setBackground(Color.WHITE);
            this.setPreferredSize(new Dimension(600, steps.length * rowHeight + 50));
            this.setMaximumSize(new Dimension(1000, steps.length * rowHeight + 50));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(Theme.primaryTan);
            int barHeight = (steps.length - 1) * rowHeight + circleSize;
            g2.fill(new RoundRectangle2D.Float(barX, 10, barWidth, barHeight + 20, barWidth, barWidth));

            for (int i = 0; i < steps.length; i++) {
                int yPos = 10 + (i * rowHeight);
                int centerY = yPos + (barWidth / 2);

                g2.setFont(Theme.CanvaSansBold.deriveFont(24f));
                g2.setColor(Theme.primaryRed);
                FontMetrics fm = g2.getFontMetrics();
                int textY = centerY + (fm.getAscent() / 2) - 2;
                g2.drawString(steps[i], textX + 30, textY);

                int triSize = 15;
                int triX = textX;
                int triY = centerY;

                Polygon tri = new Polygon();
                tri.addPoint(triX, triY);
                tri.addPoint(triX + triSize, triY - triSize);
                tri.addPoint(triX + triSize, triY + triSize);
                g2.fillPolygon(tri);

                if (i == currentStep) {
                    g2.setColor(Theme.primaryRed);
                    int cOffset = (barWidth - circleSize) / 2;
                    g2.fillOval(barX + cOffset - 8, yPos + 2, barWidth + 10, barWidth + 10);
                }
            }
        }
    }
}