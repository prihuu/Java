package com.example;

import controller.PetController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.Pet;
import view.PetView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Pet pet = new Pet(270, 170);

        PetView view = new PetView();

        new PetController(pet, view);

        StackPane root = new StackPane(view.getCanvas());

        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Virtual Pet");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
