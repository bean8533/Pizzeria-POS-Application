import javax.swing.*;
import java.awt.*;

public class MenuPage {

    // Colors
    Color primaryRed = new Color(0xF05B48);
    Color secondaryRed = new Color(0xFF7D7D);
    Color tertiaryRed = new Color(0xF6D5D0);
    Color primaryTan = new Color(0xEFEDE4);
    Color secondaryTan = new Color(0xD0AE9A);

    // Images
    ImageIcon logo = new ImageIcon("images/base menu images/logo_scaled.png");
        // Crust
    ImageIcon thinCrustIcon = new ImageIcon("images/base menu images/crust/thin.png");
    ImageIcon regularCrustIcon = new ImageIcon("images/base menu images/crust/regular.png");
    ImageIcon panCrustIcon = new ImageIcon("images/base menu images/crust/pan.png");
        // Desserts
    ImageIcon brownieIcon = new ImageIcon("images/base menu images/desserts/brownie.png");
    ImageIcon cinnarollIcon = new ImageIcon("images/base menu images/desserts/cinnaroll.png");
    ImageIcon cookieIcon = new ImageIcon("images/base menu images/desserts/cookie.png");
    ImageIcon donutIcon = new ImageIcon("images/base menu images/desserts/donut.png");
    ImageIcon groundBeefIcon = new ImageIcon("images/base menu images/desserts/ground_beef.png");
        // Drinks
    ImageIcon cokeIcon = new ImageIcon("images/base menu images/drinks/coke.png");
    ImageIcon dietCokeIcon = new ImageIcon("images/base menu images/drinks/diet_coke.png");
    ImageIcon spriteIcon = new ImageIcon("images/base menu images/drinks/sprite.png");
    ImageIcon teaIcon = new ImageIcon("images/base menu images/drinks/sweet_tea.png");
    ImageIcon waterIcon = new ImageIcon("images/base menu images/drinks/water.png");
        // Icons
    ImageIcon cartIcon = new ImageIcon("images/base menu images/icons/cart.png");
    ImageIcon checkIcon = new ImageIcon("images/base menu images/icons/check_mark.png");
    ImageIcon arrowIcon = new ImageIcon("images/base menu images/icons/dropdown_arrow.png");
    ImageIcon errorIcon = new ImageIcon("images/base menu images/icons/error.png");
    ImageIcon homeIcon = new ImageIcon("images/base menu images/icons/home.png");
    ImageIcon xIcon = new ImageIcon("images/base menu images/icons/x_mark.png");
        // Pizza
    ImageIcon cheesePizzaIcon = new ImageIcon("images/base menu images/pizza/cheese_pizza.png");
    ImageIcon pepperoniPizzaIcon = new ImageIcon("images/base menu images/pizza/pepperoni_pizza.png");
        // Sauces
    ImageIcon alfredoIcon = new ImageIcon("images/base menu images/sauces/alfredo.png");
    ImageIcon marinaraIcon = new ImageIcon("images/base menu images/sauces/marinara.png");
        // Sides
    ImageIcon subIcon = new ImageIcon("images/base menu images/sides/club_sub.png");
    ImageIcon saladIcon = new ImageIcon("images/base menu images/sides/greek_salad.png");
    ImageIcon meatballsIcon = new ImageIcon("images/base menu images/sides/meatballs.png");
    ImageIcon calzoneIcon = new ImageIcon("images/base menu images/sides/veg_calzone.png");
    ImageIcon wingsIcon = new ImageIcon("images/base menu images/sides/wings.png");
        // Toppings
    ImageIcon baconIcon = new ImageIcon("images/base menu images/toppings/bacon.png");
    ImageIcon beefIcon = new ImageIcon("images/base menu images/toppings/beef.png");
    ImageIcon cheeseIcon = new ImageIcon("images/base menu images/toppings/cheese.png");
    ImageIcon chickenIcon = new ImageIcon("images/base menu images/toppings/chicken.png");
    ImageIcon jalapenoIcon = new ImageIcon("images/base menu images/toppings/chicken.png");
    ImageIcon mushroomIcon = new ImageIcon("images/base menu images/toppings/mushroom.png");
    ImageIcon oliveIcon = new ImageIcon("images/base menu images/toppings/olive.png");
    ImageIcon onionIcon = new ImageIcon("images/base menu images/toppings/onion.png");
    ImageIcon pepperoniIcon = new ImageIcon("images/base menu images/toppings/pepperoni.png");
    ImageIcon pineappleIcon = new ImageIcon("images/base menu images/toppings/pineapple.png");
    ImageIcon sausageIcon = new ImageIcon("images/base menu images/toppings/sausage.png");

    JFrame frame = new JFrame();

    JPanel bannerPanel = new JPanel(); // Banner

    // Menu sections
    JPanel pizzasPanel = new JPanel();
    JPanel drinksPanel = new JPanel();
    JPanel sidesPanel = new JPanel();
    JPanel dessertsPanel = new JPanel();
    JPanel saucesPanel = new JPanel();

    public MenuPage() {
        // Banner pane
        bannerPanel.setBackground(primaryTan);
        bannerPanel.setLayout(new BorderLayout());
        bannerPanel.setPreferredSize(new Dimension(0, 120));

        // Logo
        JLabel logoLabel = new JLabel();
        Image image = logo.getImage();
        Image newimg = image.getScaledInstance(192, 108,  java.awt.Image.SCALE_SMOOTH);
        logo = new ImageIcon(newimg);

        logoLabel.setIcon(logo);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bannerPanel.add(logoLabel, BorderLayout.CENTER);

        // Cart
        JLabel cartLabel = new JLabel();
        image = cartIcon.getImage();
        newimg = image.getScaledInstance(119, 72,  java.awt.Image.SCALE_SMOOTH);
        cartIcon = new ImageIcon(newimg);

        cartLabel.setIcon(cartIcon);
        cartLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        bannerPanel.add(cartLabel, BorderLayout.EAST);

        // Home
        JLabel homeLabel = new JLabel();
        image = homeIcon.getImage();
        newimg = image.getScaledInstance(72, 72,  java.awt.Image.SCALE_SMOOTH);
        homeIcon = new ImageIcon(newimg);

        homeLabel.setIcon(homeIcon);
        homeLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        bannerPanel.add(homeLabel, BorderLayout.WEST);



        // Pizzas pane
        pizzasPanel.setBackground(Color.white);
        pizzasPanel.setLayout(new GridLayout(5,1));

        // Pizza pane sections
        JPanel sizePanel = new JPanel();
        JPanel crustPanel = new JPanel();
        JPanel toppingsPanel = new JPanel();



        // Frame setup
        frame.add(bannerPanel, BorderLayout.NORTH);
        frame.add(pizzasPanel, BorderLayout.CENTER);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 1130);
        frame.setVisible(true);
    }

}
