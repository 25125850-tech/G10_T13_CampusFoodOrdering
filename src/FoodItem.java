/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusfoodordering;

public class FoodItem extends MenuItem {

    public FoodItem(String itemID, String name, double price) {
        super(itemID, name, price);
    }

    @Override
    public String getCategory() {
        return "Food";
    }
}


