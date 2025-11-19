package src;

import javax.swing.*;

public class ReviewOrder extends JFrame
{
    private JButton placeOrderButton;
    private JPanel ReviewOrderScreen;
    private JLabel ReviewOrderTitle;

    public ReviewOrder() {
        setTitle("Review Order Screen");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(350, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }


    public static void main(String[] args)
    {
        new ReviewOrder();
    }

}

