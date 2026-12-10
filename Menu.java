/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package campusfoodordering;

public class Menu {

    private MenuItem[] items;
    private int itemCount;

    // Constructor
    public Menu() {
        items = new MenuItem[50];
        itemCount = 0;
    }

    // Add item
    public void addItem(MenuItem item) {

        if (itemCount < items.length) {
            items[itemCount] = item;
            itemCount++;
        } else {
            System.out.println("Menu is full!");
        }
    }

    // Find item
    public MenuItem findItem(String itemID) {

        for (int i = 0; i < itemCount; i++) {

            if (items[i].getItemID().equals(itemID)) {
                return items[i];
            }
        }

        return null;
    }

    // Display menu
    public void displayMenu() {

        System.out.println("AVAILABLE MENU");

        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getItemDetails());
        }
    }

    // Get number of menu items
    public int getItemCount() {
        return itemCount;
    }

    // Get item from array
    public MenuItem getItem(int index) {
        return items[index];
    }
}
