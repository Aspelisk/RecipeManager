package com.example.recipemanager.controller;

import com.example.recipemanager.model.Recipe;
import com.example.recipemanager.model.RecipeStore;
import com.example.recipemanager.util.ShoppingListGenerator;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {
    @FXML private TableView<Recipe> recipesTable;
    @FXML private TableColumn<Recipe, String> colTitle, colCuisine, colCategory;
    @FXML private TextField searchIngredient;
    @FXML private TextField searchCategory;
    @FXML private TextArea shoppingListOutput;

    private RecipeStore store = RecipeStore.getInstance();

    @FXML
    public void initialize() {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colCuisine.setCellValueFactory(new PropertyValueFactory<>("cuisine"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));

        recipesTable.setItems(store.getRecipes());
    }

    @FXML
    private void handleSearch() {
        ObservableList<Recipe> result = store.getRecipes();
        if (!searchIngredient.getText().isBlank()) {
            result = store.searchByIngredient(searchIngredient.getText());
        }
        if (!searchCategory.getText().isBlank()) {
            result = store.searchByCategory(searchCategory.getText());
        }
        recipesTable.setItems(result);
    }

    @FXML
    private void handleAdd() {
        RecipeFormController.showDialog(null);
        handleSearch(); // обновить таблицу
    }

    @FXML
    private void handleEdit() {
        Recipe selected = recipesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            RecipeFormController.showDialog(selected);
            handleSearch();
        } else {
            showAlert("Выберите рецепт для редактирования");
        }
    }

    @FXML
    private void handleDelete() {
        Recipe selected = recipesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            store.deleteRecipe(selected.getId());
            handleSearch();
        }
    }

    @FXML
    private void handleGenerateShoppingList() {
        var selected = recipesTable.getSelectionModel().getSelectedItems();
        String list = selected.isEmpty()
                ? ShoppingListGenerator.generateAll(store.getRecipes())
                : ShoppingListGenerator.generate(selected);
        shoppingListOutput.setText(list);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Внимание");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}