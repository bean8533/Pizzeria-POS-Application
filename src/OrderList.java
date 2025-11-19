import java.util.ArrayList;

public class OrderList {

    // Attributes

    private ArrayList<Order> currentOrders;
    private ArrayList<Order> pastOrders;

    // Methods

    // Constructor

    public OrderList() {
        currentOrders = new ArrayList<>();
        pastOrders = new ArrayList<>();
    }

    // Setters

    public void addCurrentOrder(Order order) {
        currentOrders.add(order);
    }

    public void removeCurrentOrder(Order order) {
        currentOrders.remove(order);
    }

    public void addPastOrder(Order order) {
        pastOrders.add(order);
    }

    public void removePastOrder(Order order) {
        pastOrders.remove(order);
    }

    // Getters

    public ArrayList<Order> getCurrentOrders() {
        return currentOrders;
    }

    public ArrayList<Order> getPastOrders() {
        return pastOrders;
    }
}
