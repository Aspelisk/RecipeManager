package com.example.recipemanager.controller;

import com.example.recipemanager.model.Ingredient;
import com.example.recipemanager.model.Recipe;
import com.example.recipemanager.model.RecipeStore;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;

public class RecipeFormController {
    @FXML private TextField titleField, cuisineField, categoryField, instructionsField;
    @FXML private TableView<Ingredient> ingredientsTable;
    @FXML private TableColumn<Ingredient, String> colName, colQty, colUnit;
    @FXML private TextField ingName, ingQty, ingUnit;

    private Recipe editingRecipe;
    private final ObservableList<Ingredient> currentIngredients = FXCollections.observableArrayList();
    private Stage dialogStage;

    @FXML
    public void initialize() {
        colName.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getName()));
        colQty.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(String.valueOf(c.getValue().getQuantity())));
        colUnit.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getUnit()));
        ingredientsTable.setItems(currentIngredients);
    }

    public void setRecipe(Recipe recipe) {
        this.editingRecipe = recipe;
        if (recipe != null) {
            titleField.setText(recipe.getTitle());
            cuisineField.setText(recipe.getCuisine());
            categoryField.setText(recipe.getCategory());
            instructionsField.setText(recipe.getInstructions());
            currentIngredients.setAll(recipe.getIngredients());
        }
    }

    @FXML
    private void handleAddIngredient() {
        try {
            String name = ingName.getText().trim();
            double qty = Double.parseDouble(ingQty.getText().trim());
            String unit = ingUnit.getText().trim();
            currentIngredients.add(new Ingredient(name, qty, unit));
            ingName.clear(); ingQty.clear(); ingUnit.clear();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Неверное количество").show();
        }
    }

    @FXML
    private void handleRemoveIngredient() {
        Ingredient selected = ingredientsTable.getSelectionModel().getSelectedItem();
        if (selected != null) currentIngredients.remove(selected);
    }

    @FXML
    private void handleSave() {
        if (titleField.getText().isBlank()) {
            new Alert(Alert.AlertType.ERROR, "Название рецепта обязательно").show();
            return;
        }
        Recipe recipe = (editingRecipe != null) ? editingRecipe : new Recipe();
        recipe.setTitle(titleField.getText().trim());
        recipe.setCuisine(cuisineField.getText().trim());
        recipe.setCategory(categoryField.getText().trim());
        recipe.setInstructions(instructionsField.getText().trim());
        recipe.getIngredients().clear();
        recipe.getIngredients().addAll(currentIngredients);

        if (editingRecipe == null) {
            RecipeStore.getInstance().addRecipe(recipe);
        } else {
            RecipeStore.getInstance().updateRecipe(recipe);
        }
        dialogStage.close();
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

    public static void showDialog(Recipe recipe) {
        try {
            FXMLLoader loader = new FXMLLoader(RecipeFormController.class.getResource("/fxml/RecipeForm.fxml"));
            Stage stage = new Stage();
            stage.setTitle(recipe == null ? "Новый рецепт" : "Редактирование");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            RecipeFormController controller = loader.getController();
            controller.dialogStage = stage;
            controller.setRecipe(recipe);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}