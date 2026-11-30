package com.example;

import controller.CurrencyController;
import view.CurrencyView;
import javafx.application.Application;
import javafx.stage.Stage;

public class CurrencyConverterApp extends Application {

    @Override
    public void start(Stage stage) {

        //creates the view
        CurrencyView view = new CurrencyView();

        //connects the view to the controller
        CurrencyController controller =
                new CurrencyController(view);

        //sets up the window
        stage.setTitle("Currency Converter");

        var scene = view.getScene();

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.setResizable(false);

        //shows the application
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
