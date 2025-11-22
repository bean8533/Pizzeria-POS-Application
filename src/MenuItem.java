package src;

import java.util.ArrayList;

public class MenuItem {

    // Attributes

    private String itemName;
    private String itemDescription;
    private String menuSection;
    private ArrayList<String> itemIngredients;
    private boolean itemStatus;
    private double itemPrice;
    private String itemImage;

    // Methods

    // Constructor

    public MenuItem(String itemName, String itemDescription, String menuSection, ArrayList<String> itemIngredients, boolean itemStatus, double itemPrice, String itemImage) {
        this.itemName = itemName;
        this.itemDescription = itemDescription;
        this.menuSection = menuSection;
        this.itemIngredients = itemIngredients;
        this.itemStatus = itemStatus;
        this.itemPrice = itemPrice;
        this.itemImage = itemImage;
    }

    // Setters

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public void setMenuSection(String menuSection) {
        this.menuSection = menuSection;
    }

    public void setItemIngredients(ArrayList<String> itemIngredients) {
        this.itemIngredients = itemIngredients;
    }

    public void setItemStatus(boolean itemStatus) {
        this.itemStatus = itemStatus;
    }

    public void setItemPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }

    public void setItemImage(String itemImage) {
        this.itemImage = itemImage;
    }

    // Getters

    public String getItemName() {
        return itemName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public String getMenuSection() {
        return menuSection;
    }

    public ArrayList<String> getItemIngredients() {
        return itemIngredients;
    }

    public boolean isItemStatus() {
        return itemStatus;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public String getItemImage() {
        return itemImage;
    }
}
