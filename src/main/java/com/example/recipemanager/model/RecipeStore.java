package com.example.recipemanager.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.stream.Collectors;

public class RecipeStore {
    private static final RecipeStore INSTANCE = new RecipeStore();
    private final ObservableList<Recipe> recipes = FXCollections.observableArrayList();

    private RecipeStore() {}
    public static RecipeStore getInstance() { return INSTANCE; }

    public ObservableList<Recipe> getRecipes() { return recipes; }

    public void addRecipe(Recipe recipe) { recipes.add(recipe); }

    public void updateRecipe(Recipe updated) {
        recipes.replaceAll(r -> r.getId().equals(updated.getId()) ? updated : r);
    }

    public void deleteRecipe(String id) {
        recipes.removeIf(r -> r.getId().equals(id));
    }

    public ObservableList<Recipe> searchByIngredient(String query) {
        if (query == null || query.trim().isEmpty()) return recipes;
        String q = query.trim().toLowerCase();
        return FXCollections.observableArrayList(recipes.stream()
                .filter(r -> r.getIngredients().stream()
                        .anyMatch(i -> i.getName().toLowerCase().contains(q)))
                .collect(Collectors.toList()));
    }

    public ObservableList<Recipe> searchByCategory(String query) {
        if (query == null || query.trim().isEmpty()) return recipes;
        String q = query.trim().toLowerCase();
        return FXCollections.observableArrayList(recipes.stream()
                .filter(r -> r.getCategory().toLowerCase().contains(q) ||
                        r.getCuisine().toLowerCase().contains(q))
                .collect(Collectors.toList()));
    }
}