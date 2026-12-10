/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Athar ASUS V16
 */




package campusfoodordering;

import java.io.IOException;

public class FileManagerTest {

    public static void main(String[] args) {

        FileManager fileManager = new FileManager();

        RecommendationEngine engine =
                new RecommendationEngine();

        try {

            // STEP 1: Load menu
            Menu menu = fileManager.loadMenu();

            System.out.println("AVAILABLE MENU");

            menu.displayMenu();

            // STEP 2: Display order history
            System.out.println("\nORDER HISTORY");

            for (int i = 0; i < menu.getItemCount(); i++) {

                MenuItem item = menu.getItem(i);

                int totalSold = fileManager.getTotalSold(
                        item.getItemID());

                System.out.println(item.getName()
                        + " - Total sold: " + totalSold);
            }

            // STEP 3: Test recommendation
            System.out.println("\nFOOD RECOMMENDATION TEST");

            System.out.println(engine.getRecommendation(menu));

            System.out.println("\nRecommendation test completed!");

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}




