package src;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.Color;


public class ReviewOrder extends JFrame
{
    // store current payment method
    String paymentMethod = "None";   // Payment method set to none by default

    // List of all Elements in Review Order Screen
    private JButton placeOrderButton;
    private JPanel ReviewOrderScreen;
    private JLabel ReviewOrderTitle;
    private JLabel CustomerOrder;
    private JLabel CustomerOrderPrices;
    private JButton AddCardButton;
    private JButton CreditCardButton;
    private JButton CashButton;
    private JLabel PaymentText;
    private JButton backToCartButton;
    private JPanel AddCard;
    private JTextField cardNumberTextField;
    private JTextField experationDateTextField;
    private JTextField CCVTextField;
    private JPanel PlaceOrderErrorPanel;
    private JLabel PlaceOrderErrorMessage;

    JFrame frame;
    JLabel logo;
    ImageIcon image;

    // class method
    public ReviewOrder() {

        // setup for UI Panel
        setContentPane(ReviewOrderScreen); // add Panel to class method so elements will appear
        setTitle("Review Order Screen"); // set the title for the UI panel
        setDefaultCloseOperation(EXIT_ON_CLOSE); // force program to stop when UI panel is closed
        setSize(400, 600); // set the size of the UI panel
        setLocationRelativeTo(null); // I do not know
        setVisible(true); // make the UI panel visible when program is run
        AddCard.setVisible(false); // Set Add Card Panel to not visible
        PlaceOrderErrorPanel.setVisible(false); // Set Error panel to not visible

        // trying to get the logo to appear, ignore this for now
        frame = new JFrame("Logo");
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        try {
            image = new ImageIcon(getClass().getResource("/Images/logo.png"));
            logo = new JLabel(image);
            frame.add(logo);
        }
        catch(Exception e) {
            System.out.print("Image Not Found");
        }


        // Customer Order List

        // Sample Customer Order Hardcoded
        ArrayList<String> sampleOrder = new ArrayList<String>();
        sampleOrder.add("Pepperoni Pizza");
        sampleOrder.add("Coke");
        sampleOrder.add("Cookie");
        sampleOrder.add("Water");

        // Sample Order Prices Hardcoded
        ArrayList<String> samplePrices = new ArrayList<String>();
        samplePrices.add("$14.00");
        samplePrices.add("$2.50");
        samplePrices.add("$3.00");
        samplePrices.add("$1.50");


        // Extract all items from order and add to a string
        String order = "<html>"; // initialize new string to store customer order
        for (int i = 0; i < sampleOrder.size(); i++) // loop to cycle through each item in the customer order
        {
            order += sampleOrder.get(i) + "<br>"; // add each item to the order string
        }
        order += "</html>"; // final part of order to allow different items to be on different lines

        // Extract all prices from order and add to a string
        String prices = "<html>"; //initialize new string to store customer order prices
        for (int i = 0; i < sampleOrder.size(); i++) // loop to cycle through each item price in the customer order
        {
            prices += samplePrices.get(i) + "<br>"; //add each price to the prices string
        }
        prices += "</html>"; // final part of prices to allow different prices to be on different lines

        CustomerOrder.setText(order); // set the text field of the customer order label to the order string
        CustomerOrderPrices.setText(prices); //set the text field of the customer order prices label to the prices string

        // Cash Button
        CashButton.addActionListener(new ActionListener() //create a listener to give button functionality
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                CashButton.setBackground(new Color(221, 134, 104));   // selected
                CreditCardButton.setBackground(new Color(229, 91, 64)); // unselected
                AddCardButton.setBackground(new Color(229, 91, 64)); // unselected
                paymentMethod = "Card"; //update payment method
                AddCard.setVisible(false);
                PlaceOrderErrorPanel.setVisible((false));
            }
        });
        // Credit Card Button
        CreditCardButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                CashButton.setBackground(new Color(229, 91, 64));   // unselected
                CreditCardButton.setBackground(new Color(221, 134, 104)); // selected
                AddCardButton.setBackground(new Color(229, 91, 64)); // unselected
                paymentMethod = "Card"; //update payment method
                AddCard.setVisible(false);
                PlaceOrderErrorPanel.setVisible((false));
            }
        });
        // Add New Card Button
        AddCardButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                CashButton.setBackground(new Color(229, 91, 64));  // unselected
                CreditCardButton.setBackground(new Color(229, 91, 64));  // unselected
                AddCardButton.setBackground(new Color(221, 134, 104));  // selected
                AddCard.setVisible(true);  // open panel to enter new card information
                PlaceOrderErrorPanel.setVisible((false));
                if ((cardNumberTextField.getText().length() == 16) && CCVTextField.getText().length() == 3 && experationDateTextField.getText().length() == 8) // Check if correct card information has been inputted
                {
                    paymentMethod = "Card";  // set payment method to card
                }
                else //if correct card information has not been inputted
                {
                    paymentMethod = "None";  // set payment method to none
                }
            }
        });
        // Place Order Button
        placeOrderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (paymentMethod.equals("None")) // Check for selected payment option
                {
                    PlaceOrderErrorPanel.setVisible((true)); // Print an error message if no payment selected
                }
                else // Transition to Receipt Screen
                {

                }
            }
        });
    }
// light orange - 221, 134, 104   -  selected
// dark orange - 229, 91, 64      -  not selected



    public static void main(String[] args)
    {
        new ReviewOrder();
    }

}

