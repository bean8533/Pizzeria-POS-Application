import java.util.ArrayList;

public class Menu {

    // Attributes
    ArrayList<MenuItem> menuItems = new ArrayList<>();

    // Methods

    // Constructor

    public Menu() {}

    // Setters

    public void addMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
    }

    public void removeMenuItem(MenuItem menuItem) {
        menuItems.remove(menuItem);
    }

    // Getters

    public MenuItem getMenuItem(String name) {
        for (MenuItem menuItem : menuItems) {
            if (menuItem.getName().equals(name)) {
                return menuItem;
            }
        }

        return null;
    }

    public ArrayList<MenuItem> getMenuItemsBySection(String section) {
        ArrayList<MenuItem> menuItemsInSection = new ArrayList<>();

        for (MenuItem menuItem : menuItems) {
            if (menuItem.getName().equals(section)) {
                menuItemsInSection.add(menuItem);
            }
        }

        return menuItemsInSection;
    }
}
