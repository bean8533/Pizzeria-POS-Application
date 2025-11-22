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
    ImageIcon cinnarollIcon = new ImageIcon("images/base menu images/desserts/cinnaroll.jpg");
    ImageIcon cookieIcon = new ImageIcon("images/base menu images/desserts/cookie.png");
    ImageIcon donutIcon = new ImageIcon("images/base menu images/desserts/donut.jpg");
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

    JPanel menuPanel = new JPanel();

    JLabel pizzaSectionLabel = new JLabel();
    JLabel drinksSectionLabel = new JLabel();
    JLabel sidesSectionLabel = new JLabel();
    JLabel dessertsSectionLabel = new JLabel();
    JLabel saucesSectionLabel = new JLabel();

    private JPanel selectedSizePanel = null;
    private JPanel selectedCrustPanel = null;

    private double currentSizePrice = 0.0;
    private double currentToppingsPrice = 0.0;

    private JLabel addToCartLabel;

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



        menuPanel.setBackground(Color.white);
        menuPanel.setLayout(new BorderLayout());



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

        cartLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // TODO: Take to cart
            }
        });

        // Home
        JLabel homeLabel = new JLabel();
        image = homeIcon.getImage();
        newimg = image.getScaledInstance(72, 72,  java.awt.Image.SCALE_SMOOTH);
        homeIcon = new ImageIcon(newimg);

        homeLabel.setIcon(homeIcon);
        homeLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        bannerPanel.add(homeLabel, BorderLayout.WEST);

        homeLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // TODO: Take to homepage
            }
        });



        // Sections pane
        sectionsPanel.setBackground(Color.white);
        sectionsPanel.setLayout(new FlowLayout());
        sectionsPanel.setPreferredSize(new Dimension(0, 120));

        sectionsPanel.add(pizzaSectionLabel);
        sectionsPanel.add(drinksSectionLabel);
        sectionsPanel.add(sidesSectionLabel);
        sectionsPanel.add(dessertsSectionLabel);
        sectionsPanel.add(saucesSectionLabel);

        saucesSectionLabel.setIcon(marinaraIcon);
        sectionsPanel.add(saucesSectionLabel);

        menuPanel.add(sectionsPanel, BorderLayout.NORTH);



        JPanel sectionOptionsPanel = new JPanel();
        sectionOptionsPanel.setBackground(Color.white);
        CardLayout cardLayout = new CardLayout();
        sectionOptionsPanel.setLayout(cardLayout);

        menuPanel.add(sectionOptionsPanel, BorderLayout.CENTER);

        // Pizza section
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
        sizeButtonPanel.add(createSizeBox("Large", "$13.00", false, CanvaSans));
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
        crustButtonPanel.add(createCrustBox("Regular", regularCrustIcon, false, CanvaSans));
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
        toppingsOptionsPanel.add(createToppingBox("Pepperoni", "$1.00", pepperoniIcon, false, CanvaSans));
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

        addToCartLabel = new JLabel("Add to Cart     $0.00");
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
        pizzaRequiredPanel.setVisible(false);



        JPanel pizzaWrapperPanel = new JPanel();
        pizzaWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        pizzaWrapperPanel.setBackground(Color.WHITE);

        pizzaWrapperPanel.add(sizePanel);
        pizzaWrapperPanel.add(crustPanel);
        pizzaWrapperPanel.add(toppingsPanel);
        pizzaWrapperPanel.add(cartPanel);
        pizzaWrapperPanel.add(pizzaRequiredPanel);



        // Drinks panel
        JPanel drinksPanel = new JPanel();
        drinksPanel.setBackground(primaryTan);
        drinksPanel.setLayout(new BorderLayout());
        drinksPanel.setPreferredSize(new Dimension(765, 600));
        drinksPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel drinksTitleLabel = new JLabel("Beverages");
        drinksTitleLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 28f));
        drinksTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        drinksPanel.add(drinksTitleLabel, BorderLayout.NORTH);

        JPanel drinksGrid = new JPanel();
        drinksGrid.setBackground(primaryTan);
        drinksGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        drinksGrid.add(createItemPanel("Coke", "$2.50", cokeIcon, CanvaSans));
        drinksGrid.add(createItemPanel("Diet Coke", "$2.50", dietCokeIcon, CanvaSans));
        drinksGrid.add(createItemPanel("Sprite", "$2.50", spriteIcon, CanvaSans));
        drinksGrid.add(createItemPanel("Sweet Tea", "$2.50", teaIcon, CanvaSans));
        drinksGrid.add(createItemPanel("Water", "$1.50", waterIcon, CanvaSans));

        drinksPanel.add(drinksGrid, BorderLayout.CENTER);

        JPanel drinksWrapperPanel = new JPanel();
        drinksWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        drinksWrapperPanel.setBackground(Color.WHITE);

        drinksWrapperPanel.add(drinksPanel);



        // Sides panel
        JPanel sidesPanel = new JPanel();
        sidesPanel.setBackground(primaryTan);
        sidesPanel.setLayout(new BorderLayout());
        sidesPanel.setPreferredSize(new Dimension(765, 600));
        sidesPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel sidesTitleLabel = new JLabel("Sides");
        sidesTitleLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 28f));
        sidesTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        sidesPanel.add(sidesTitleLabel, BorderLayout.NORTH);

        JPanel sidesGrid = new JPanel();
        sidesGrid.setBackground(primaryTan);
        sidesGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        sidesGrid.add(createItemPanel("Hot Wings", "$8.00", wingsIcon, CanvaSans));
        sidesGrid.add(createItemPanel("Meatballs", "$6.00", meatballsIcon, CanvaSans));
        sidesGrid.add(createItemPanel("Club Sub", "$8.00", subIcon, CanvaSans));
        sidesGrid.add(createItemPanel("Veg Calzone", "$6.00", calzoneIcon, CanvaSans));
        sidesGrid.add(createItemPanel("Greek Salad", "$6.00", saladIcon, CanvaSans));

        sidesPanel.add(sidesGrid, BorderLayout.CENTER);

        JPanel sidesWrapperPanel = new JPanel();
        sidesWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        sidesWrapperPanel.setBackground(Color.WHITE);

        sidesWrapperPanel.add(sidesPanel);



        // Dessert panel
        JPanel dessertPanel = new JPanel();
        dessertPanel.setBackground(primaryTan);
        dessertPanel.setLayout(new BorderLayout());
        dessertPanel.setPreferredSize(new Dimension(765, 600));
        dessertPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel dessertTitleLabel = new JLabel("Desserts");
        dessertTitleLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 28f));
        dessertTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        dessertPanel.add(dessertTitleLabel, BorderLayout.NORTH);

        JPanel dessertGrid = new JPanel();
        dessertGrid.setBackground(primaryTan);
        dessertGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        dessertGrid.add(createItemPanel("Brownie", "$3.00", brownieIcon, CanvaSans));
        dessertGrid.add(createItemPanel("Cookie", "$3.00", cookieIcon, CanvaSans));
        dessertGrid.add(createItemPanel("Ground Beef", "$1.00", groundBeefIcon, CanvaSans));
        dessertGrid.add(createItemPanel("Donut", "$4.00", donutIcon, CanvaSans));
        dessertGrid.add(createItemPanel("Cinnaroll", "$4.00", cinnarollIcon, CanvaSans));

        dessertPanel.add(dessertGrid, BorderLayout.CENTER);

        JPanel dessertWrapperPanel = new JPanel();
        dessertWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        dessertWrapperPanel.setBackground(Color.WHITE);

        dessertWrapperPanel.add(dessertPanel);



        // Sauce panel
        JPanel saucePanel = new JPanel();
        saucePanel.setBackground(primaryTan);
        saucePanel.setLayout(new BorderLayout());
        saucePanel.setPreferredSize(new Dimension(765, 350));
        saucePanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel sauceTitleLabel = new JLabel("Desserts");
        sauceTitleLabel.setFont(CanvaSansBold.deriveFont(Font.BOLD, 28f));
        sauceTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        saucePanel.add(sauceTitleLabel, BorderLayout.NORTH);

        JPanel sauceGrid = new JPanel();
        sauceGrid.setBackground(primaryTan);
        sauceGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        sauceGrid.add(createItemPanel("Marinara", "$1.00", marinaraIcon, CanvaSans));
        sauceGrid.add(createItemPanel("Alfredo", "$1.00", alfredoIcon, CanvaSans));

        saucePanel.add(sauceGrid, BorderLayout.CENTER);

        JPanel sauceWrapperPanel = new JPanel();
        sauceWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        sauceWrapperPanel.setBackground(Color.WHITE);

        sauceWrapperPanel.add(saucePanel);



        sectionOptionsPanel.add(pizzaWrapperPanel, "PIZZA");
        sectionOptionsPanel.add(drinksWrapperPanel, "DRINKS");
        sectionOptionsPanel.add(sidesWrapperPanel, "SIDES");
        sectionOptionsPanel.add(dessertWrapperPanel, "DESSERTS");
        sectionOptionsPanel.add(sauceWrapperPanel, "SAUCES");



        java.awt.event.MouseAdapter clickHandler = new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                JLabel clickedLabel = (JLabel) e.getSource();

                updateSectionIcons(clickedLabel);

                if (clickedLabel == pizzaSectionLabel) {
                    cardLayout.show(sectionOptionsPanel, "PIZZA");
                } else if (clickedLabel == drinksSectionLabel) {
                    cardLayout.show(sectionOptionsPanel, "DRINKS");
                } else if (clickedLabel == sidesSectionLabel) {
                    cardLayout.show(sectionOptionsPanel, "SIDES");
                } else if (clickedLabel == dessertsSectionLabel) {
                    cardLayout.show(sectionOptionsPanel, "DESSERTS");
                } else if (clickedLabel == saucesSectionLabel) {
                    cardLayout.show(sectionOptionsPanel, "SAUCES");
                }
            }
        };

        updateSectionIcons(pizzaSectionLabel);

        pizzaSectionLabel.addMouseListener(clickHandler);
        drinksSectionLabel.addMouseListener(clickHandler);
        sidesSectionLabel.addMouseListener(clickHandler);
        dessertsSectionLabel.addMouseListener(clickHandler);
        saucesSectionLabel.addMouseListener(clickHandler);



        addToCartLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (selectedSizePanel == null || selectedCrustPanel == null) {
                    pizzaRequiredPanel.setVisible(true);
                } else {
                    pizzaRequiredPanel.setVisible(false);

                    // TODO: Add pizza to cart
                    System.out.println("Pizza added to cart: $" + (currentSizePrice + currentToppingsPrice));
                }
            }

            public void mousePressed(java.awt.event.MouseEvent e) {
                addToCartLabel.setBackground(primaryRed.darker());
            }

            public void mouseReleased(java.awt.event.MouseEvent e) {
                addToCartLabel.setBackground(primaryRed);
            }
        });



        // Frame setup
        frame.add(bannerPanel, BorderLayout.NORTH);
        frame.add(menuPanel, BorderLayout.CENTER);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 1200);
        frame.setVisible(true);
    }

    private JPanel createSizeBox(String text, String price, boolean isSelected, Font font) {
        JPanel box = new JPanel();
        box.setLayout(new GridLayout(2, 1));
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(140, 70));

        double priceVal = Double.parseDouble(price.replace("$", ""));

        // Border
        Color borderColor = isSelected ? secondaryRed : secondaryTan;
        box.setBorder(BorderFactory.createLineBorder(borderColor, 3, true));

        box.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (selectedSizePanel != null) {
                    selectedSizePanel.setBorder(BorderFactory.createLineBorder(secondaryTan, 3, true));
                }

                selectedSizePanel = box;
                box.setBorder(BorderFactory.createLineBorder(secondaryRed, 3, true));

                currentSizePrice = priceVal;
                updateCartTotalLabel();
            }
        });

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

        box.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (selectedCrustPanel != null) {
                    selectedCrustPanel.setBorder(BorderFactory.createLineBorder(secondaryTan, 3, true));
                }

                selectedCrustPanel = box;
                box.setBorder(BorderFactory.createLineBorder(secondaryRed, 3, true));
            }
        });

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

        double priceVal = Double.parseDouble(price.replace("$", ""));

        box.putClientProperty("isSelected", false);

        // Border
        box.setBorder(BorderFactory.createLineBorder(secondaryTan, 3, true));

        box.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                boolean currentlySelected = (boolean) box.getClientProperty("isSelected");

                if (currentlySelected) {
                    box.setBorder(BorderFactory.createLineBorder(secondaryTan, 3, true));
                    box.putClientProperty("isSelected", false);
                    currentToppingsPrice -= priceVal;
                } else {
                    box.setBorder(BorderFactory.createLineBorder(secondaryRed, 3, true));
                    box.putClientProperty("isSelected", true);
                    currentToppingsPrice += priceVal;
                }

                updateCartTotalLabel();
            }
        });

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

    private JPanel createItemPanel(String name, String price, ImageIcon icon, Font font) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(0, 10));
        panel.setBackground(primaryTan);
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
        bottomPanel.setBackground(primaryTan);
        bottomPanel.setPreferredSize(new Dimension(180, 50));

        // Text
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(primaryTan);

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
        plusBtn.setForeground(primaryRed);
        plusBtn.setPreferredSize(new Dimension(40, 40));
        plusBtn.setBackground(primaryTan);
        plusBtn.setOpaque(true);
        plusBtn.setBorder(BorderFactory.createLineBorder(primaryRed, 3, true));

        plusBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                double priceVal = Double.parseDouble(price.replace("$", ""));

                // TODO: Add to cart
            }

            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                plusBtn.setBackground(tertiaryRed);
            }
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                plusBtn.setBackground(primaryTan);
            }
        });

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 5));
        btnWrapper.setBackground(primaryTan);
        btnWrapper.add(plusBtn);

        bottomPanel.add(btnWrapper, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateCartTotalLabel() {
        double total = currentSizePrice + currentToppingsPrice;
        addToCartLabel.setText(String.format("Add to Cart     $%.2f", total));
    }

    private ImageIcon resizeIcon(ImageIcon icon, int size) {
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(size, size, java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newImg);
    }

    private void updateSectionIcons(JLabel selectedLabel) {
        int big = 120;
        int small = 90;

        pizzaSectionLabel.setIcon(resizeIcon(cheesePizzaIcon, small));
        drinksSectionLabel.setIcon(resizeIcon(cokeIcon, small));
        sidesSectionLabel.setIcon(resizeIcon(wingsIcon, small));
        dessertsSectionLabel.setIcon(resizeIcon(brownieIcon, small));
        saucesSectionLabel.setIcon(resizeIcon(marinaraIcon, small));

        if (selectedLabel == pizzaSectionLabel) {
            pizzaSectionLabel.setIcon(resizeIcon(cheesePizzaIcon, big));
        } else if (selectedLabel == drinksSectionLabel) {
            drinksSectionLabel.setIcon(resizeIcon(cokeIcon, big));
        } else if (selectedLabel == sidesSectionLabel) {
            sidesSectionLabel.setIcon(resizeIcon(wingsIcon, big));
        } else if (selectedLabel == dessertsSectionLabel) {
            dessertsSectionLabel.setIcon(resizeIcon(brownieIcon, big));
        } else if (selectedLabel == saucesSectionLabel) {
            saucesSectionLabel.setIcon(resizeIcon(marinaraIcon, big));
        }
    }
}
