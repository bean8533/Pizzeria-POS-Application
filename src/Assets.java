package src;

import javax.swing.*;
import java.net.URL;

public class Assets {
    private static ImageIcon loadIcon(String path) {
        URL resource = Assets.class.getResource("/" + path);
        if (resource == null && path.startsWith("images/")) {
            resource = Assets.class.getResource("/Images/" + path.substring("images/".length()));
        }
        if (resource != null) {
            return new ImageIcon(resource);
        }
        return new ImageIcon(path);
    }

    // Logo
    public static final ImageIcon logo = loadIcon("images/base menu images/logo_scaled.png");

    // Crust
    public static final ImageIcon thinCrustIcon = loadIcon("images/base menu images/crust/thin.png");
    public static final ImageIcon regularCrustIcon = loadIcon("images/base menu images/crust/regular.png");
    public static final ImageIcon panCrustIcon = loadIcon("images/base menu images/crust/pan.png");

    // Desserts
    public static final ImageIcon brownieIcon = loadIcon("images/base menu images/desserts/brownie.png");
    public static final ImageIcon cinnarollIcon = loadIcon("images/base menu images/desserts/cinnaroll.jpg");
    public static final ImageIcon cookieIcon = loadIcon("images/base menu images/desserts/cookie.png");
    public static final ImageIcon donutIcon = loadIcon("images/base menu images/desserts/donut.jpg");
    public static final ImageIcon groundBeefIcon = loadIcon("images/base menu images/desserts/ground_beef.png");

    // Drinks
    public static final ImageIcon cokeIcon = loadIcon("images/base menu images/drinks/coke.png");
    public static final ImageIcon dietCokeIcon = loadIcon("images/base menu images/drinks/diet_coke.png");
    public static final ImageIcon spriteIcon = loadIcon("images/base menu images/drinks/sprite.png");
    public static final ImageIcon teaIcon = loadIcon("images/base menu images/drinks/sweet_tea.png");
    public static final ImageIcon waterIcon = loadIcon("images/base menu images/drinks/water.png");

    // Icons
    public static final ImageIcon cartIcon = loadIcon("images/base menu images/icons/cart.png");
    public static final ImageIcon checkIcon = loadIcon("images/base menu images/icons/check_mark.png");
    public static final ImageIcon arrowIcon = loadIcon("images/base menu images/icons/dropdown_arrow.png");
    public static final ImageIcon errorIcon = loadIcon("images/base menu images/icons/error.png");
    public static final ImageIcon homeIcon = loadIcon("images/base menu images/icons/home.png");
    public static final ImageIcon xIcon = loadIcon("images/base menu images/icons/x_mark.png");

    // Pizza
    public static final ImageIcon cheesePizzaIcon = loadIcon("images/base menu images/pizza/cheese_pizza.png");
    public static final ImageIcon customPizzaIcon = loadIcon("images/base menu images/pizza/custom_pizza.png");
    public static final ImageIcon pepperoniPizzaIcon = loadIcon("images/base menu images/pizza/pepperoni_pizza.png");

    // Sauces
    public static final ImageIcon alfredoIcon = loadIcon("images/base menu images/sauces/alfredo.png");
    public static final ImageIcon marinaraIcon = loadIcon("images/base menu images/sauces/marinara.png");

    // Sides
    public static final ImageIcon subIcon = loadIcon("images/base menu images/sides/club_sub.png");
    public static final ImageIcon saladIcon = loadIcon("images/base menu images/sides/greek_salad.png");
    public static final ImageIcon meatballsIcon = loadIcon("images/base menu images/sides/meatballs.png");
    public static final ImageIcon calzoneIcon = loadIcon("images/base menu images/sides/veg_calzone.png");
    public static final ImageIcon wingsIcon = loadIcon("images/base menu images/sides/wings.png");

    // Toppings
    public static final ImageIcon baconIcon = loadIcon("images/base menu images/toppings/bacon.png");
    public static final ImageIcon beefIcon = loadIcon("images/base menu images/toppings/beef.png");
    public static final ImageIcon cheeseIcon = loadIcon("images/base menu images/toppings/cheese.png");
    public static final ImageIcon chickenIcon = loadIcon("images/base menu images/toppings/chicken.png");
    public static final ImageIcon jalapenoIcon = loadIcon("images/base menu images/toppings/jalapeno.png");
    public static final ImageIcon mushroomIcon = loadIcon("images/base menu images/toppings/mushroom.png");
    public static final ImageIcon oliveIcon = loadIcon("images/base menu images/toppings/olive.png");
    public static final ImageIcon onionIcon = loadIcon("images/base menu images/toppings/onion.png");
    public static final ImageIcon pepperoniIcon = loadIcon("images/base menu images/toppings/pepperoni.png");
    public static final ImageIcon pineappleIcon = loadIcon("images/base menu images/toppings/pineapple.png");
    public static final ImageIcon sausageIcon = loadIcon("images/base menu images/toppings/sausage.png");
}
