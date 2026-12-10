/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusfoodordering;

public abstract class MenuItem {

    protected String itemID;
    protected String name;
    protected double price;

    public MenuItem(String itemID, String name, double price) {
        this.itemID = itemID;
        this.name = name;
        this.price = price;
    }

    public String getItemID() {
        return itemID;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getCategory();

    public String getItemDetails() {
        return itemID + " - " + name + " - RM"
                + String.format("%.2f", price)
                + " - " + getCategory();
    }
}
