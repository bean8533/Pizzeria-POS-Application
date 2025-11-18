import java.util.ArrayList;

public class MenuItem {

    // Attributes

    private String name;
    private String description;
    private String menuSection;
    private ArrayList<String> ingredients;
    private boolean status;
    private double price;
    private String image;

    // Methods

    // Constructor

    public MenuItem(String name, String description, String menuSection, ArrayList<String> ingredients, boolean status, double price, String image) {
        this.name = name;
        this.description = description;
        this.menuSection = menuSection;
        this.ingredients = ingredients;
        this.status = status;
        this.price = price;
        this.image = image;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMenuSection(String menuSection) {
        this.menuSection = menuSection;
    }

    public void setIngredients(ArrayList<String> ingredients) {
        this.ingredients = ingredients;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // Getters

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getMenuSection() {
        return menuSection;
    }

    public ArrayList<String> getIngredients() {
        return ingredients;
    }

    public boolean isStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    public String getImage() {
        return image;
    }
}
