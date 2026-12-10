/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package campusfoodordering;

public class Order {

    private OrderItem[] items;
    private int itemCount;

    // Constructor
    public Order() {
        items = new OrderItem[10];
        itemCount = 0;
    }

    // Add item to order
    public void addOrderItem(OrderItem item) {

        if (itemCount < items.length) {
            items[itemCount] = item;
            itemCount++;
        } else {
            System.out.println("Order is full!");
        }
    }

    // Calculate total price
    public double getTotalPrice() {

        double total = 0;

        for (int i = 0; i < itemCount; i++) {
            total = total + items[i].getSubtotal();
        }

        return total;
    }

    // Display order details
    public String getOrderDetails() {

        String details = "ORDER DETAILS\n";

        for (int i = 0; i < itemCount; i++) {

            details = details
                    + items[i].getOrderDetails() + "\n";
        }

        details = details + "Total: RM"
                + String.format("%.2f", getTotalPrice());

        return details;
    }

    // Get number of order items
    public int getItemCount() {
        return itemCount;
    }

    // Get order item from array
    public OrderItem getItem(int index) {
        return items[index];
    }
}


