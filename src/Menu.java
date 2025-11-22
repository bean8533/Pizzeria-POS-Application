package src;

import java.util.ArrayList;

public class Menu {

    // Attributes
    ArrayList<MenuItem> menuItems;

    // Methods

    // Constructor

    public Menu() {
        menuItems = new ArrayList<>();
    }

    // Setters

    public void addMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
    }

    public void removeMenuItem(MenuItem menuItem) {
        menuItems.remove(menuItem);
    }

    // Getters

    public MenuItem getMenuItem(String itemName) {
        for (MenuItem menuItem : menuItems) {
            if (menuItem.getItemName().equals(itemName)) {
                return menuItem;
            }
        }

        return null;
    }

    public ArrayList<MenuItem> getMenuItemsBySection(String sectionName) {
        ArrayList<MenuItem> menuItemsInSection = new ArrayList<>();

        for (MenuItem menuItem : menuItems) {
            if (menuItem.getItemName().equals(sectionName)) {
                menuItemsInSection.add(menuItem);
            }
        }

        return menuItemsInSection;
    }
}
