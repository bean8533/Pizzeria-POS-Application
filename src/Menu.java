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

    public ArrayList<MenuItem> getMenuItems() {
        return menuItems;
    }
}
