package com.example.recipemanager.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Recipe {
    private final String id;
    private String title;
    private String cuisine;
    private String category;
    private String instructions;
    private List<Ingredient> ingredients = new ArrayList<>();

    public Recipe() { this.id = UUID.randomUUID().toString(); }

    public Recipe(String title, String cuisine, String category, String instructions) {
        this();
        this.title = title;
        this.cuisine = cuisine;
        this.category = category;
        this.instructions = instructions;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    public List<Ingredient> getIngredients() { return ingredients; }
}