package com.example.recipemanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainView.fxml"));
        stage.setTitle("Менеджер рецептов");
        stage.setScene(new Scene(loader.load(), 800, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}