package com.example.recipemanager.util;

import com.example.recipemanager.model.Ingredient;
import com.example.recipemanager.model.Recipe;
import javafx.collections.ObservableList;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ShoppingListGenerator {
    public static String generateAll(ObservableList<Recipe> recipes) {
        return generate(recipes);
    }

    public static String generate(ObservableList<Recipe> selected) {
        Map<String, String> grouped = new TreeMap<>();
        for (Recipe r : selected) {
            for (Ingredient i : r.getIngredients()) {
                String key = i.getName().toLowerCase().trim() + " (" + i.getUnit() + ")";
                //grouped.merge(key, i.getQuantity(), Double::sum);
            }
        }

        StringBuilder sb = new StringBuilder("🛒 Список покупок:\n");
        grouped.forEach((name, qty) -> sb.append(String.format("- %s: %.1f\n", name, qty)));
        return sb.toString().trim();
    }
}