/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */

package campusfoodordering;

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create food items
        FoodItem food1 = new FoodItem(
                "F001", "Nasi Lemak", 6.00
        );

        FoodItem food2 = new FoodItem(
                "F002", "Fried Rice", 8.00
        );

        // STEP 2: Create drink items
        DrinkItem drink1 = new DrinkItem(
                "D001", "Teh Tarik", 3.00
        );

        DrinkItem drink2 = new DrinkItem(
                "D002", "Iced Milo", 4.00
        );

        // STEP 3: Display food information
        System.out.println("FOOD INFORMATION");
        System.out.println(food1.getItemDetails());

        // STEP 4: Display drink information
        System.out.println("\nDRINK INFORMATION");
        System.out.println(drink1.getItemDetails());

        // STEP 5: Test OrderItem
        System.out.println("\nORDER ITEM TEST");

        OrderItem order1 = new OrderItem(food1, 2);

        System.out.println(order1.getOrderDetails());

        // STEP 6: Test Order
        System.out.println("\nORDER CLASS TEST");

        Order customerOrder = new Order();

        customerOrder.addOrderItem(order1);

        OrderItem order2 = new OrderItem(drink1, 1);

        customerOrder.addOrderItem(order2);

        System.out.println(customerOrder.getOrderDetails());

        // STEP 7: Test Menu
        System.out.println("\nMENU CLASS TEST");

        Menu menu = new Menu();

        menu.addItem(food1);
        menu.addItem(food2);
        menu.addItem(drink1);
        menu.addItem(drink2);

        menu.displayMenu();

        // STEP 8: Search menu item
        System.out.println("\nSEARCH MENU ITEM");

        MenuItem foundItem = menu.findItem("F001");

        if (foundItem != null) {
            System.out.println("Item found:");
            System.out.println(foundItem.getItemDetails());
        } else {
            System.out.println("Item not found!");
        }

        // STEP 9: Test OrderingService
        System.out.println("\nORDERING SERVICE TEST");

        Order serviceOrder = new Order();

        OrderingService service =
                new OrderingService(menu, serviceOrder);

        try {

            // Add Nasi Lemak, quantity 2
            service.addItem("F001", 2);

            // Add Teh Tarik, quantity 1
            service.addItem("D001", 1);

            // Display customer's order
            System.out.println(
                    service.getOrder().getOrderDetails()
            );

        } catch (InvalidQuantityException
                | ItemNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // STEP 10: Test invalid quantity
        System.out.println("\nINVALID QUANTITY TEST");

        try {

            service.addItem("F001", 0);

        } catch (InvalidQuantityException
                | ItemNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // STEP 11: Test item not found
        System.out.println("\nITEM NOT FOUND TEST");

        try {

            service.addItem("F999", 1);

        } catch (InvalidQuantityException
                | ItemNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // STEP 12: Test empty order
        System.out.println("\nEMPTY ORDER TEST");

        Order emptyOrder = new Order();

        OrderingService emptyService =
                new OrderingService(menu, emptyOrder);

        try {

            emptyService.checkOrder();

            System.out.println("Order is valid!");

        } catch (EmptyOrderException e) {

            System.out.println("Error: " + e.getMessage());
        }

    }
}




