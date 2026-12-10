/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */





package campusfoodordering;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.File;

public class FileManager {

    // Save menu into text file
    public void saveMenu(Menu menu) throws IOException {

        FileWriter writer = new FileWriter("menu.txt");

        for (int i = 0; i < menu.getItemCount(); i++) {

            MenuItem item = menu.getItem(i);

            writer.write(item.getItemID() + ","
                    + item.getName() + ","
                    + item.getPrice() + ","
                    + item.getCategory() + "\n");
        }

        writer.close();
    }

    // Load menu from text file
    public Menu loadMenu() throws IOException {

        Menu menu = new Menu();

        File file = new File("menu.txt");

        if (!file.exists()) {
            return menu;
        }

        BufferedReader reader = new BufferedReader(
                new FileReader("menu.txt"));

        String line = reader.readLine();

        while (line != null) {

            String[] data = line.split(",");
            if (data.length != 4) {
            line = reader.readLine();
            continue;
}

            String id = data[0];
            String name = data[1];
            double price = Double.parseDouble(data[2]);
            String category = data[3];

            if (category.equals("Food")) {

                FoodItem food = new FoodItem(id, name, price);
                menu.addItem(food);

            } else if (category.equals("Drink")) {

                DrinkItem drink = new DrinkItem(id, name, price);
                menu.addItem(drink);
            }

            line = reader.readLine();
        }

        reader.close();

        return menu;
    }

    // Save customer orders
    public void saveOrder(Order order) throws IOException {

        FileWriter writer = new FileWriter("orders.txt", true);

        for (int i = 0; i < order.getItemCount(); i++) {

            OrderItem item = order.getItem(i);

            writer.write(item.getItem().getItemID() + ","
                    + item.getQuantity() + "\n");
        }

        writer.close();
    }

    // Calculate total quantity sold
    public int getTotalSold(String itemID) throws IOException {

        int total = 0;

        File file = new File("orders.txt");

        if (!file.exists()) {
            return total;
        }

        BufferedReader reader = new BufferedReader(
                new FileReader("orders.txt"));

        String line = reader.readLine();

        while (line != null) {

            String[] data = line.split(",");

            if (data[0].equals(itemID)) {

                int quantity = Integer.parseInt(data[1]);

                total = total + quantity;
            }

            line = reader.readLine();
        }

        reader.close();

        return total;
    }
}

