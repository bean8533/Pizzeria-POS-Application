package src;

import javax.swing.*;

public class ReviewOrder extends JFrame
{
    private JButton placeOrderButton;
    private JPanel ReviewOrderScreen;
    private JLabel ReviewOrderTitle;

    JFrame frame;
    JLabel logo;
    ImageIcon image;

    public ReviewOrder() {
        setTitle("Review Order Screen");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(350, 600);
        setLocationRelativeTo(null);
        setVisible(true);

        frame = new JFrame("Logo");
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        try {
            image = new ImageIcon(getClass().getResource("logo.png"));
            logo = new JLabel(image);
            frame.add(logo);
        }
        catch(Exception e) {
            System.out.print("Image Not Found");
        }
    }



    public static void main(String[] args)
    {
        new ReviewOrder();
    }

}

