/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package campusfoodordering;

public class OrderingService {

    // Store the menu
    private Menu menu;

    // Store the customer's order
    private Order order;

    // Constructor
    public OrderingService(Menu menu, Order order) {
        this.menu = menu;
        this.order = order;
    }

    // Add an item to the customer's order
    public void addItem(String itemID, int quantity)
            throws InvalidQuantityException, ItemNotFoundException {

        // STEP 1: Check quantity
        if (quantity <= 0) {
            throw new InvalidQuantityException(
                    "Quantity must be greater than zero!"
            );
        }

        // STEP 2: Find the item in the menu
        MenuItem item = menu.findItem(itemID);

        // STEP 3: Check whether item exists
        if (item == null) {
            throw new ItemNotFoundException(
                    "Item ID " + itemID + " was not found!"
            );
        }

        // STEP 4: Create OrderItem
        OrderItem orderItem = new OrderItem(item, quantity);

        // STEP 5: Add it to the order
        order.addOrderItem(orderItem);
    }

    // Get the customer's order
    public Order getOrder() {
        return order;
    }
    public void checkOrder() throws EmptyOrderException {

    if (order.getItemCount() == 0) {

        throw new EmptyOrderException(
                "Cannot place an empty order!"
        );

    }
}
}

