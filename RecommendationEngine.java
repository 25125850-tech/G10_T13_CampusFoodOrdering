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

public class RecommendationEngine {

    private FileManager fileManager;

    // Constructor
    public RecommendationEngine() {

        fileManager = new FileManager();
    }

    // Find the most popular food
    public MenuItem recommendPopularFood(Menu menu)
            throws IOException {

        MenuItem popularFood = null;

        int highestSold = 0;

        // Check every menu item
        for (int i = 0; i < menu.getItemCount(); i++) {

            MenuItem item = menu.getItem(i);

            // Recommend food only
            if (item.getCategory().equals("Food")) {

                int totalSold = fileManager.getTotalSold(
                        item.getItemID());

                // Compare total quantity sold
                if (totalSold > highestSold) {

                    highestSold = totalSold;

                    popularFood = item;
                }
            }
        }

        return popularFood;
    }

    // Display recommendation
    public String getRecommendation(Menu menu)
            throws IOException {

        MenuItem item = recommendPopularFood(menu);

        if (item == null) {

            return "No food recommendation available yet.";
        }

        return "Recommended Food: " + item.getName()
                + "\nPrice: RM"
                + String.format("%.2f", item.getPrice());
    }
}

