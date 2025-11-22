package src;

import java.util.ArrayList;

public class Order {

    // Attributes

    private ArrayList<MenuItem> orderItems;
    private String orderStatus;
    private final String customerName;

    // Methods

    // Constructor

    public Order(String orderStatus, String customerName) {
        this.orderStatus = orderStatus;
        this.customerName = customerName;
        this.orderItems = new ArrayList<>();
    }

    // Setters

    public void addItem(MenuItem menuItem) {
        orderItems.add(menuItem);
    }

    public void removeItem(MenuItem menuItem) {
        orderItems.remove(menuItem);
    }

    public void setStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    // Getters

    public ArrayList<MenuItem> getOrderItems() {
        return orderItems;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getOrderPrice() {
        double orderPrice = 0;

        for (MenuItem menuItem : orderItems) {
            orderPrice += menuItem.getItemPrice();
        }

        return orderPrice;
    }
}
