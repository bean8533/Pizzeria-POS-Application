import javax.swing.*;
import java.awt.*;
import java.io.File;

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
    ImageIcon jalapenoIcon = new ImageIcon("images/base menu images/toppings/jalapeno.png");
    ImageIcon mushroomIcon = new ImageIcon("images/base menu images/toppings/mushroom.png");
    ImageIcon oliveIcon = new ImageIcon("images/base menu images/toppings/olive.png");
    ImageIcon onionIcon = new ImageIcon("images/base menu images/toppings/onion.png");
    ImageIcon pepperoniIcon = new ImageIcon("images/base menu images/toppings/pepperoni.png");
    ImageIcon pineappleIcon = new ImageIcon("images/base menu images/toppings/pineapple.png");
    ImageIcon sausageIcon = new ImageIcon("images/base menu images/toppings/sausage.png");

    JFrame frame = new JFrame();

    JPanel bannerPanel = new JPanel(); // Banner

    JPanel sectionsPanel = new JPanel(); // Sections selection

    // Menu sections
    JPanel pizzasPanel = new JPanel();
    JPanel drinksPanel = new JPanel();
    JPanel sidesPanel = new JPanel();
    JPanel dessertsPanel = new JPanel();
    JPanel saucesPanel = new JPanel();

    public MenuPage() {
        // Load font
        Font CanvaSans = new Font("SansSerif", Font.PLAIN, 20);
        Font CanvaSansBold = new Font("SansSerif", Font.BOLD, 20);
        try {
            File fontFile = new File("fonts/CanvaSans.ttf");
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);

            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);

            CanvaSans = customFont.deriveFont(24f);

            fontFile = new File("fonts/CanvaSansBold.ttf");
            customFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);

            GraphicsEnvironment ge2 = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge2.registerFont(customFont);

            CanvaSansBold = customFont.deriveFont(24f);
        } catch (Exception e) {
            e.printStackTrace();
        }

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



        // Sections pane
        sectionsPanel.setBackground(Color.white);
        sectionsPanel.setLayout(new FlowLayout());
        sectionsPanel.setPreferredSize(new Dimension(0, 120));

        // Pizza
        JLabel pizzaSectionLabel = new JLabel();
        image = cheesePizzaIcon.getImage();
        newimg = image.getScaledInstance(120, 120,  java.awt.Image.SCALE_SMOOTH);
        cheesePizzaIcon = new ImageIcon(newimg);

        pizzaSectionLabel.setIcon(cheesePizzaIcon);
        sectionsPanel.add(pizzaSectionLabel);

        // Drinks
        JLabel drinksSectionLabel = new JLabel();
        image = cokeIcon.getImage();
        newimg = image.getScaledInstance(120, 120,  java.awt.Image.SCALE_SMOOTH);
        cokeIcon = new ImageIcon(newimg);

        drinksSectionLabel.setIcon(cokeIcon);
        sectionsPanel.add(drinksSectionLabel);

        // Sides
        JLabel sidesSectionLabel = new JLabel();
        image = wingsIcon.getImage();
        newimg = image.getScaledInstance(120, 120,  java.awt.Image.SCALE_SMOOTH);
        wingsIcon = new ImageIcon(newimg);

        sidesSectionLabel.setIcon(wingsIcon);
        sectionsPanel.add(sidesSectionLabel);

        // Desserts
        JLabel dessertsSectionLabel = new JLabel();
        image = brownieIcon.getImage();
        newimg = image.getScaledInstance(120, 120,  java.awt.Image.SCALE_SMOOTH);
        brownieIcon = new ImageIcon(newimg);

        dessertsSectionLabel.setIcon(brownieIcon);
        sectionsPanel.add(dessertsSectionLabel);

        // Sauces
        JLabel saucesSectionLabel = new JLabel();
        image = marinaraIcon.getImage();
        newimg = image.getScaledInstance(120, 120,  java.awt.Image.SCALE_SMOOTH);
        marinaraIcon = new ImageIcon(newimg);

        saucesSectionLabel.setIcon(marinaraIcon);
        sectionsPanel.add(saucesSectionLabel);



        // Pizzas pane
        pizzasPanel.setBackground(Color.white);
        pizzasPanel.setLayout(new BorderLayout());

        JPanel pizzasOptionsPanel = new JPanel();
        pizzasOptionsPanel.setBackground(Color.white);
        pizzasOptionsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        // Pizza pane sections
        // Pizza
        // Size
        JPanel sizePanel = new JPanel();
        sizePanel.setBackground(primaryTan);
        sizePanel.setLayout(new BorderLayout());
        sizePanel.setPreferredSize(new Dimension(765, 140));
        sizePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel sizeTitleLabel = new JLabel("<html>Choose Size<font color='#F05B48'>*</font></html>");
        sizeTitleLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 28f));
        sizeTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));

        sizePanel.add(sizeTitleLabel, BorderLayout.NORTH);

        JPanel sizeButtonPanel = new JPanel();
        sizeButtonPanel.setBackground(primaryTan);
        sizeButtonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 0));

        sizeButtonPanel.add(createSizeBox("Extra large", "$15.00", false, CanvaSans));
        sizeButtonPanel.add(createSizeBox("Large", "$13.00", true, CanvaSans));
        sizeButtonPanel.add(createSizeBox("Medium", "$12.00", false, CanvaSans));
        sizeButtonPanel.add(createSizeBox("Small", "$10.00", false, CanvaSans));

        sizePanel.add(sizeButtonPanel, BorderLayout.CENTER);

        // Crust
        JPanel crustPanel = new JPanel();
        crustPanel.setBackground(primaryTan);
        crustPanel.setPreferredSize(new Dimension(765, 220));
        crustPanel.setLayout(new BorderLayout());
        crustPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel crustTitleLabel = new JLabel("<html>Choose Crust<font color='#F05B48'>*</font></html>");
        crustTitleLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 28f));
        crustTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));

        crustPanel.add(crustTitleLabel, BorderLayout.NORTH);

        JPanel crustButtonPanel = new JPanel();
        crustButtonPanel.setBackground(primaryTan);
        crustButtonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 0));

        crustButtonPanel.add(createCrustBox("Thin Crust", thinCrustIcon, false, CanvaSans));
        crustButtonPanel.add(createCrustBox("Regular", regularCrustIcon, true, CanvaSans));
        crustButtonPanel.add(createCrustBox("Pan", panCrustIcon, false, CanvaSans));

        crustPanel.add(crustButtonPanel, BorderLayout.CENTER);

        // Toppings
        JPanel toppingsPanel = new JPanel();
        toppingsPanel.setBackground(primaryTan);
        toppingsPanel.setLayout(new BorderLayout());
        toppingsPanel.setPreferredSize(new Dimension(765, 275));
        toppingsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel toppingsTitleLabel = new JLabel("Choose Toppings");
        toppingsTitleLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 24f));
        toppingsTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));
        toppingsPanel.add(toppingsTitleLabel, BorderLayout.NORTH);

        JPanel toppingsOptionsPanel = new JPanel();
        toppingsOptionsPanel.setBackground(primaryTan);

        toppingsOptionsPanel.setLayout(new GridLayout(3, 4, 15, 15));

        toppingsOptionsPanel.add(createToppingBox("Cheese", "$1.00", cheeseIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Onion", "$1.00", onionIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Pineapple", "$1.00", pineappleIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Jalapeno", "$1.00", jalapenoIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Olive", "$1.00", oliveIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Mushroom", "$1.00", mushroomIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Pepperoni", "$1.00", pepperoniIcon, true, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Chicken", "$2.00", chickenIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Sausage", "$1.00", sausageIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Bacon", "$1.00", baconIcon, false, CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Beef", "$1.00", beefIcon, false, CanvaSans));

        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        toppingsOptionsPanel.add(spacer);

        toppingsPanel.add(toppingsOptionsPanel, BorderLayout.CENTER);

        // Add to cart
        JPanel cartPanel = new JPanel();
        cartPanel.setBackground(Color.white);
        cartPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JLabel addToCartLabel = new JLabel("Add to Cart     $" + "00.00");
        addToCartLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 28f));
        addToCartLabel.setForeground(Color.white);
        addToCartLabel.setBackground(primaryRed);
        addToCartLabel.setOpaque(true);
        addToCartLabel.setBorder(BorderFactory.createEmptyBorder(10, 120, 10, 120));
        cartPanel.add(addToCartLabel);

        // Error
        JPanel pizzaRequiredPanel = new JPanel();
        pizzaRequiredPanel.setBackground(Color.white);
        pizzaRequiredPanel.setLayout(new BorderLayout());
        pizzaRequiredPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JLabel pizzaRequiredLabel = new JLabel("All Fields marked * are required");

        image = errorIcon.getImage();
        newimg = image.getScaledInstance(40, 40,  java.awt.Image.SCALE_SMOOTH);
        errorIcon = new ImageIcon(newimg);

        pizzaRequiredLabel.setIcon(logo);
        pizzaRequiredLabel.setIcon(errorIcon);

        pizzaRequiredLabel.setFont(CanvaSans.deriveFont(Font.PLAIN, 28f));
        pizzaRequiredLabel.setForeground(primaryRed);
        pizzaRequiredLabel.setBackground(tertiaryRed);
        pizzaRequiredLabel.setOpaque(true);
        pizzaRequiredLabel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(primaryRed, 3, true)
                , BorderFactory.createEmptyBorder(5, 33, 5, 33)));
        pizzaRequiredPanel.add(pizzaRequiredLabel, BorderLayout.WEST);



        pizzasPanel.add(sectionsPanel, BorderLayout.NORTH);
        pizzasPanel.add(pizzasOptionsPanel, BorderLayout.CENTER);
        pizzasOptionsPanel.add(sizePanel);
        pizzasOptionsPanel.add(crustPanel);
        pizzasOptionsPanel.add(toppingsPanel);
        pizzasOptionsPanel.add(cartPanel);
        pizzasOptionsPanel.add(pizzaRequiredPanel);



        // Frame setup
        frame.add(bannerPanel, BorderLayout.NORTH);
        frame.add(pizzasPanel, BorderLayout.CENTER);
        pizzasPanel.add(pizzasOptionsPanel, BorderLayout.CENTER);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 1200);
        frame.setVisible(true);
    }

    private JPanel createSizeBox(String text, String price, boolean isSelected, Font font) {
        JPanel box = new JPanel();
        box.setLayout(new GridLayout(2, 1));
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(140, 70));

        // Border
        Color borderColor = isSelected ? secondaryRed : secondaryTan;
        box.setBorder(BorderFactory.createLineBorder(borderColor, 3, true));

        // Size
        JLabel nameLabel = new JLabel(text);
        nameLabel.setFont(font.deriveFont(Font.BOLD, 16f)); // Use the passed font
        nameLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 0, 0));
        box.add(nameLabel);

        // Price
        JPanel priceWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        priceWrapper.setBackground(Color.WHITE);

        JLabel priceLabel = new JLabel(price);
        priceLabel.setFont(font.deriveFont(Font.PLAIN, 14f));

        // Highlight
        priceLabel.setOpaque(true);
        priceLabel.setBackground(tertiaryRed);
        priceLabel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));

        priceWrapper.add(priceLabel);
        box.add(priceWrapper);

        return box;
    }

    private JPanel createCrustBox(String text, ImageIcon icon, boolean isSelected, Font font) {
        JPanel box = new JPanel();
        box.setLayout(new BorderLayout());
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(180, 150));

        // Border
        Color borderColor = isSelected ? secondaryRed : secondaryTan;
        box.setBorder(BorderFactory.createLineBorder(borderColor, 3, true));

        // Image
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(180, 144, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImg));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 20, 0));
        box.add(imageLabel, BorderLayout.CENTER);

        // Name
        JLabel nameLabel = new JLabel(text);
        nameLabel.setFont(font.deriveFont(Font.BOLD, 18f));
        nameLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 0));
        box.add(nameLabel, BorderLayout.SOUTH);

        return box;
    }

    private JPanel createToppingBox(String name, String price, ImageIcon icon, boolean isSelected, Font font) {
        JPanel box = new JPanel();
        box.setLayout(new BorderLayout());
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(175, 30));

        // Border
        Color borderColor = isSelected ? secondaryRed : secondaryTan;
        box.setBorder(BorderFactory.createLineBorder(borderColor, 3, true));

        // Image
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(45, 45, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImg));
        imageLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 10));
        box.add(imageLabel, BorderLayout.WEST);

        // Text
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new GridLayout(2, 1));
        textPanel.setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(font.deriveFont(Font.BOLD, 15f));

        JLabel priceLabel = new JLabel(price);
        priceLabel.setFont(font.deriveFont(Font.PLAIN, 12f));

        textPanel.add(nameLabel);
        textPanel.add(priceLabel);

        box.add(textPanel, BorderLayout.CENTER);

        return box;
    }
}
