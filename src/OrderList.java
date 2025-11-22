package src;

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

    public void addOrder(Order order) {
        currentOrders.add(order);
    }

    public void archiveOrder(Order order) {
        pastOrders.add(order);
        currentOrders.remove(order);
    }

    // Getters

    public ArrayList<Order> getCurrentOrders() {
        return currentOrders;
    }

    public ArrayList<Order> getPastOrders() {
        return pastOrders;
    }
}
