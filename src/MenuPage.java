package src;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MenuPage extends JPanel {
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
        menuPanel.setBackground(Color.white);
        menuPanel.setLayout(new BorderLayout());

        JPanel bannerPanel = Main.bannerPanel();

        // Sections pane
        sectionsPanel.setBackground(Color.white);
        sectionsPanel.setLayout(new FlowLayout());
        sectionsPanel.setPreferredSize(new Dimension(0, 120));

        sectionsPanel.add(pizzaSectionLabel);
        sectionsPanel.add(UIBuilder.createSeparator());
        sectionsPanel.add(drinksSectionLabel);
        sectionsPanel.add(UIBuilder.createSeparator());
        sectionsPanel.add(sidesSectionLabel);
        sectionsPanel.add(UIBuilder.createSeparator());
        sectionsPanel.add(dessertsSectionLabel);
        sectionsPanel.add(UIBuilder.createSeparator());
        sectionsPanel.add(saucesSectionLabel);

        saucesSectionLabel.setIcon(Assets.marinaraIcon);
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
        sizePanel.setBackground(Theme.primaryTan);
        sizePanel.setLayout(new BorderLayout());
        sizePanel.setPreferredSize(new Dimension(765, 140));
        sizePanel.setMaximumSize(new Dimension(765, 140));
        sizePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel sizeTitleLabel = new JLabel("<html>Choose Size<font color='#F05B48'>*</font></html>");
        sizeTitleLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 28f));
        sizeTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));

        sizePanel.add(sizeTitleLabel, BorderLayout.NORTH);

        JPanel sizeButtonPanel = new JPanel();
        sizeButtonPanel.setBackground(Theme.primaryTan);
        sizeButtonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 0));

        sizeButtonPanel.add(createSizeBox("Extra large", "$15.00", false, Theme.CanvaSans));
        sizeButtonPanel.add(createSizeBox("Large", "$13.00", false, Theme.CanvaSans));
        sizeButtonPanel.add(createSizeBox("Medium", "$12.00", false, Theme.CanvaSans));
        sizeButtonPanel.add(createSizeBox("Small", "$10.00", false, Theme.CanvaSans));

        sizePanel.add(sizeButtonPanel, BorderLayout.CENTER);

        // Crust
        JPanel crustPanel = new JPanel();
        crustPanel.setBackground(Theme.primaryTan);
        crustPanel.setPreferredSize(new Dimension(765, 220));
        crustPanel.setMaximumSize(new Dimension(765, 220));
        crustPanel.setLayout(new BorderLayout());
        crustPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel crustTitleLabel = new JLabel("<html>Choose Crust<font color='#F05B48'>*</font></html>");
        crustTitleLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 28f));
        crustTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));

        crustPanel.add(crustTitleLabel, BorderLayout.NORTH);

        JPanel crustButtonPanel = new JPanel();
        crustButtonPanel.setBackground(Theme.primaryTan);
        crustButtonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 0));

        crustButtonPanel.add(createCrustBox("Thin Crust", Assets.thinCrustIcon, false, Theme.CanvaSans));
        crustButtonPanel.add(createCrustBox("Regular", Assets.regularCrustIcon, false, Theme.CanvaSans));
        crustButtonPanel.add(createCrustBox("Pan", Assets.panCrustIcon, false, Theme.CanvaSans));

        crustPanel.add(crustButtonPanel, BorderLayout.CENTER);

        // Toppings
        JPanel toppingsPanel = new JPanel();
        toppingsPanel.setBackground(Theme.primaryTan);
        toppingsPanel.setLayout(new BorderLayout());
        toppingsPanel.setPreferredSize(new Dimension(765, 275));
        toppingsPanel.setMaximumSize(new Dimension(765, 275));
        toppingsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel toppingsTitleLabel = new JLabel("Choose Toppings");
        toppingsTitleLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 24f));
        toppingsTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));
        toppingsPanel.add(toppingsTitleLabel, BorderLayout.NORTH);

        JPanel toppingsOptionsPanel = new JPanel();
        toppingsOptionsPanel.setBackground(Theme.primaryTan);

        toppingsOptionsPanel.setLayout(new GridLayout(3, 4, 15, 15));

        toppingsOptionsPanel.add(createToppingBox("Cheese", "$1.00", Assets.cheeseIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Onion", "$1.00", Assets.onionIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Pineapple", "$1.00", Assets.pineappleIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Jalapeno", "$1.00", Assets.jalapenoIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Olive", "$1.00", Assets.oliveIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Mushroom", "$1.00", Assets.mushroomIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Pepperoni", "$1.00", Assets.pepperoniIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Chicken", "$2.00", Assets.chickenIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Sausage", "$1.00", Assets.sausageIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Bacon", "$1.00", Assets.baconIcon, false, Theme.CanvaSans));
        toppingsOptionsPanel.add(createToppingBox("Beef", "$1.00", Assets.beefIcon, false, Theme.CanvaSans));

        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        toppingsOptionsPanel.add(spacer);

        toppingsPanel.add(toppingsOptionsPanel, BorderLayout.CENTER);

        // Add to cart
        JPanel cartPanel = new JPanel();
        cartPanel.setBackground(Color.white);
        cartPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        addToCartLabel = new JLabel("Add to Cart     $0.00");
        addToCartLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 28f));
        addToCartLabel.setForeground(Color.white);
        addToCartLabel.setBackground(Theme.primaryRed);
        addToCartLabel.setOpaque(true);
        addToCartLabel.setBorder(BorderFactory.createEmptyBorder(10, 120, 10, 120));
        cartPanel.add(addToCartLabel);

        // Error
        JPanel pizzaRequiredPanel = new JPanel();
        pizzaRequiredPanel.setBackground(Color.white);
        pizzaRequiredPanel.setLayout(new BorderLayout());
        pizzaRequiredPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        pizzaRequiredPanel.setMaximumSize(new Dimension(600, 100));

        JLabel pizzaRequiredLabel = new JLabel("All Fields marked * are required");

        Image image = Assets.errorIcon.getImage();
        Image newimg = image.getScaledInstance(40, 40,  java.awt.Image.SCALE_SMOOTH);
        ImageIcon errorIcon = new ImageIcon(newimg);

        image = Assets.logo.getImage();
        newimg = image.getScaledInstance(192, 108,  java.awt.Image.SCALE_SMOOTH);
        ImageIcon logo = new ImageIcon(newimg);
        pizzaRequiredLabel.setIcon(logo);
        pizzaRequiredLabel.setIcon(errorIcon);

        pizzaRequiredLabel.setFont(Theme.CanvaSans.deriveFont(Font.PLAIN, 28f));
        pizzaRequiredLabel.setForeground(Theme.primaryRed);
        pizzaRequiredLabel.setBackground(Theme.tertiaryRed);
        pizzaRequiredLabel.setOpaque(true);
        pizzaRequiredLabel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Theme.primaryRed, 3, true)
                , BorderFactory.createEmptyBorder(5, 33, 5, 33)));
        pizzaRequiredPanel.add(pizzaRequiredLabel, BorderLayout.CENTER);
        pizzaRequiredPanel.setVisible(false);



        JPanel pizzaWrapperPanel = new JPanel();
        pizzaWrapperPanel.setLayout(new BoxLayout(pizzaWrapperPanel, BoxLayout.Y_AXIS));
        pizzaWrapperPanel.setBackground(Color.WHITE);

        pizzaWrapperPanel.add(sizePanel);
        pizzaWrapperPanel.add(Box.createVerticalStrut(15)); // <--- Wrap it in .add()
        pizzaWrapperPanel.add(crustPanel);
        pizzaWrapperPanel.add(Box.createVerticalStrut(15));
        pizzaWrapperPanel.add(toppingsPanel);
        pizzaWrapperPanel.add(Box.createVerticalStrut(15));
        pizzaWrapperPanel.add(cartPanel);
        pizzaWrapperPanel.add(Box.createVerticalStrut(15));
        pizzaWrapperPanel.add(pizzaRequiredPanel);



        // Drinks panel
        JPanel drinksPanel = new JPanel();
        drinksPanel.setBackground(Theme.primaryTan);
        drinksPanel.setLayout(new BorderLayout());
        drinksPanel.setPreferredSize(new Dimension(765, 600));
        drinksPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel drinksTitleLabel = new JLabel("Beverages");
        drinksTitleLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 28f));
        drinksTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        drinksPanel.add(drinksTitleLabel, BorderLayout.NORTH);

        JPanel drinksGrid = new JPanel();
        drinksGrid.setBackground(Theme.primaryTan);
        drinksGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        drinksGrid.add(UIBuilder.createItemPanel("Coke", "$2.50", Assets.cokeIcon, Theme.CanvaSans, e -> addSingleItemToCart("Coke", "$2.50", "Drinks")));
        drinksGrid.add(UIBuilder.createItemPanel("Diet Coke", "$2.50", Assets.dietCokeIcon, Theme.CanvaSans, e -> addSingleItemToCart("Diet Coke", "$2.50", "Drinks")));
        drinksGrid.add(UIBuilder.createItemPanel("Sprite", "$2.50", Assets.spriteIcon, Theme.CanvaSans, e -> addSingleItemToCart("Sprite", "$2.50", "Drinks")));
        drinksGrid.add(UIBuilder.createItemPanel("Sweet Tea", "$2.50", Assets.teaIcon, Theme.CanvaSans, e -> addSingleItemToCart("Sweet Tea", "$2.50", "Drinks")));
        drinksGrid.add(UIBuilder.createItemPanel("Water", "$1.50", Assets.waterIcon, Theme.CanvaSans, e -> addSingleItemToCart("Water", "$1.50", "Drinks")));

        drinksPanel.add(drinksGrid, BorderLayout.CENTER);

        JPanel drinksWrapperPanel = new JPanel();
        drinksWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        drinksWrapperPanel.setBackground(Color.WHITE);

        drinksWrapperPanel.add(drinksPanel);



        // Sides panel
        JPanel sidesPanel = new JPanel();
        sidesPanel.setBackground(Theme.primaryTan);
        sidesPanel.setLayout(new BorderLayout());
        sidesPanel.setPreferredSize(new Dimension(765, 600));
        sidesPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel sidesTitleLabel = new JLabel("Sides");
        sidesTitleLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 28f));
        sidesTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        sidesPanel.add(sidesTitleLabel, BorderLayout.NORTH);

        JPanel sidesGrid = new JPanel();
        sidesGrid.setBackground(Theme.primaryTan);
        sidesGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        sidesGrid.add(UIBuilder.createItemPanel("Hot Wings", "$8.00", Assets.wingsIcon, Theme.CanvaSans, e -> addSingleItemToCart("Hot Wings", "$8.00", "Sides")));
        sidesGrid.add(UIBuilder.createItemPanel("Meatballs", "$6.00", Assets.meatballsIcon, Theme.CanvaSans, e -> addSingleItemToCart("Meatballs", "$6.00", "Sides")));
        sidesGrid.add(UIBuilder.createItemPanel("Club Sub", "$8.00", Assets.subIcon, Theme.CanvaSans, e -> addSingleItemToCart("Club Sub", "$8.00", "Sides")));
        sidesGrid.add(UIBuilder.createItemPanel("Veg Calzone", "$6.00", Assets.calzoneIcon, Theme.CanvaSans, e -> addSingleItemToCart("Veg Calzone", "$6.00", "Sides")));
        sidesGrid.add(UIBuilder.createItemPanel("Greek Salad", "$6.00", Assets.saladIcon, Theme.CanvaSans, e -> addSingleItemToCart("Greek Salad", "$6.00", "Sides")));

        sidesPanel.add(sidesGrid, BorderLayout.CENTER);

        JPanel sidesWrapperPanel = new JPanel();
        sidesWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        sidesWrapperPanel.setBackground(Color.WHITE);

        sidesWrapperPanel.add(sidesPanel);



        // Dessert panel
        JPanel dessertPanel = new JPanel();
        dessertPanel.setBackground(Theme.primaryTan);
        dessertPanel.setLayout(new BorderLayout());
        dessertPanel.setPreferredSize(new Dimension(765, 600));
        dessertPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel dessertTitleLabel = new JLabel("Desserts");
        dessertTitleLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 28f));
        dessertTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        dessertPanel.add(dessertTitleLabel, BorderLayout.NORTH);

        JPanel dessertGrid = new JPanel();
        dessertGrid.setBackground(Theme.primaryTan);
        dessertGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        dessertGrid.add(UIBuilder.createItemPanel("Brownie", "$3.00", Assets.brownieIcon, Theme.CanvaSans, e -> addSingleItemToCart("Brownie", "$3.00", "Desserts")));
        dessertGrid.add(UIBuilder.createItemPanel("Cookie", "$3.00", Assets.cookieIcon, Theme.CanvaSans, e -> addSingleItemToCart("Cookie", "$3.00", "Desserts")));
        dessertGrid.add(UIBuilder.createItemPanel("Ground Beef", "$1.00", Assets.groundBeefIcon, Theme.CanvaSans, e -> addSingleItemToCart("Ground Beef", "$1.00", "Desserts"))); // Note: Ground Beef in Desserts? Keeping as per your code.
        dessertGrid.add(UIBuilder.createItemPanel("Donut", "$4.00", Assets.donutIcon, Theme.CanvaSans, e -> addSingleItemToCart("Donut", "$4.00", "Desserts")));
        dessertGrid.add(UIBuilder.createItemPanel("Cinnaroll", "$4.00", Assets.cinnarollIcon, Theme.CanvaSans, e -> addSingleItemToCart("Cinnaroll", "$4.00", "Desserts")));

        dessertPanel.add(dessertGrid, BorderLayout.CENTER);

        JPanel dessertWrapperPanel = new JPanel();
        dessertWrapperPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        dessertWrapperPanel.setBackground(Color.WHITE);

        dessertWrapperPanel.add(dessertPanel);



        // Sauce panel
        JPanel saucePanel = new JPanel();
        saucePanel.setBackground(Theme.primaryTan);
        saucePanel.setLayout(new BorderLayout());
        saucePanel.setPreferredSize(new Dimension(765, 350));
        saucePanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel sauceTitleLabel = new JLabel("Desserts");
        sauceTitleLabel.setFont(Theme.CanvaSansBold.deriveFont(Font.BOLD, 28f));
        sauceTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        saucePanel.add(sauceTitleLabel, BorderLayout.NORTH);

        JPanel sauceGrid = new JPanel();
        sauceGrid.setBackground(Theme.primaryTan);
        sauceGrid.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        sauceGrid.add(UIBuilder.createItemPanel("Marinara", "$1.00", Assets.marinaraIcon, Theme.CanvaSans, e -> addSingleItemToCart("Marinara", "$1.00", "Sauces")));
        sauceGrid.add(UIBuilder.createItemPanel("Alfredo", "$1.00", Assets.alfredoIcon, Theme.CanvaSans, e -> addSingleItemToCart("Alfredo", "$1.00", "Sauces")));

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
                    return;
                }
                pizzaRequiredPanel.setVisible(false);

                String sizeName = "Custom Pizza";
                double totalCost = currentSizePrice + currentToppingsPrice;

                java.util.ArrayList<String> toppingsList = new java.util.ArrayList<>();

                for(Component c : toppingsOptionsPanel.getComponents()) {
                    if(c instanceof JPanel) {
                        JPanel box = (JPanel) c;
                        if(Boolean.TRUE.equals(box.getClientProperty("isSelected"))) {
                            JPanel textPanel = (JPanel) box.getComponent(1);
                            JLabel nameLbl = (JLabel) textPanel.getComponent(0);
                            toppingsList.add(nameLbl.getText());
                        }
                    }
                }

                MenuItem pizzaItem = new MenuItem(
                        "Build Your Own Pizza",
                        "Custom pizza with " + toppingsList.size() + " toppings",
                        "Pizza",
                        toppingsList,
                        true,
                        totalCost,
                        "pizza_image.png"
                );

                if(Main.currentOrder != null) {
                    Main.currentOrder.addItem(pizzaItem);
                    System.out.println("Added to cart: " + pizzaItem.getItemName() + " - $" + pizzaItem.getItemPrice());
                    System.out.println("Cart size: " + Main.currentOrder.getOrderItems().size());
                } else {
                    System.out.println("Error: No order started (Did you bypass login?)");
                }
            }

            public void mousePressed(java.awt.event.MouseEvent e) {
                addToCartLabel.setBackground(Theme.primaryRed.darker());
            }

            public void mouseReleased(java.awt.event.MouseEvent e) {
                addToCartLabel.setBackground(Theme.primaryRed);
            }
        });



        this.setLayout(new BorderLayout());
        this.add(bannerPanel, BorderLayout.NORTH);

        menuPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JScrollPane scrollPane = new JScrollPane(menuPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createSizeBox(String text, String price, boolean isSelected, Font font) {
        JPanel box = new JPanel();
        box.setLayout(new GridLayout(2, 1));
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(140, 70));

        double priceVal = Double.parseDouble(price.replace("$", ""));

        // Border
        Color borderColor = isSelected ? Theme.secondaryRed : Theme.secondaryTan;
        box.setBorder(BorderFactory.createLineBorder(borderColor, 3, true));

        box.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (selectedSizePanel != null) {
                    selectedSizePanel.setBorder(BorderFactory.createLineBorder(Theme.secondaryTan, 3, true));
                }

                selectedSizePanel = box;
                box.setBorder(BorderFactory.createLineBorder(Theme.secondaryRed, 3, true));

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
        priceLabel.setBackground(Theme.tertiaryRed);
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
        Color borderColor = isSelected ? Theme.secondaryRed : Theme.secondaryTan;
        box.setBorder(BorderFactory.createLineBorder(borderColor, 3, true));

        box.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (selectedCrustPanel != null) {
                    selectedCrustPanel.setBorder(BorderFactory.createLineBorder(Theme.secondaryTan, 3, true));
                }

                selectedCrustPanel = box;
                box.setBorder(BorderFactory.createLineBorder(Theme.secondaryRed, 3, true));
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
        box.setBorder(BorderFactory.createLineBorder(Theme.secondaryTan, 3, true));

        box.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                boolean currentlySelected = (boolean) box.getClientProperty("isSelected");

                if (currentlySelected) {
                    box.setBorder(BorderFactory.createLineBorder(Theme.secondaryTan, 3, true));
                    box.putClientProperty("isSelected", false);
                    currentToppingsPrice -= priceVal;
                } else {
                    box.setBorder(BorderFactory.createLineBorder(Theme.secondaryRed, 3, true));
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

    private void updateCartTotalLabel() {
        double total = currentSizePrice + currentToppingsPrice;
        addToCartLabel.setText(String.format("Add to Cart     $%.2f", total));
    }

    private void updateSectionIcons(JLabel selectedLabel) {
        int big = 120;
        int small = 90;

        pizzaSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.cheesePizzaIcon, small));
        drinksSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.cokeIcon, small));
        sidesSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.wingsIcon, small));
        dessertsSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.brownieIcon, small));
        saucesSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.marinaraIcon, small));

        if (selectedLabel == pizzaSectionLabel) {
            pizzaSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.cheesePizzaIcon, big));
        } else if (selectedLabel == drinksSectionLabel) {
            drinksSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.cokeIcon, big));
        } else if (selectedLabel == sidesSectionLabel) {
            sidesSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.wingsIcon, big));
        } else if (selectedLabel == dessertsSectionLabel) {
            dessertsSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.brownieIcon, big));
        } else if (selectedLabel == saucesSectionLabel) {
            saucesSectionLabel.setIcon(UIBuilder.resizeIcon(Assets.marinaraIcon, big));
        }
    }

    private void addSingleItemToCart(String name, String priceStr, String section) {
        if (Main.currentOrder == null) {
            System.out.println("Error: Log in first.");
            return;
        }
        double price = Double.parseDouble(priceStr.replace("$", ""));

        MenuItem item = new MenuItem(name, section, section, null, true, price, name);

        Main.currentOrder.addItem(item);
        System.out.println("Added " + name + " to cart.");
    }
}
