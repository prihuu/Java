package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AddCurrencyView {

    private Stage stage;

    private TextField abbreviationField;
    private TextField nameField;
    private TextField rateField;

    private Button saveButton;

    public AddCurrencyView() {

        stage = new Stage();

        //title
        Label title = new Label("Add New Currency");

        //abbreviation
        Label abbreviationLabel = new Label("Abbreviation:");
        abbreviationField = new TextField();
        abbreviationField.setPromptText("e.g. EUR");

        //name
        Label nameLabel = new Label("Currency name:");
        nameField = new TextField();
        nameField.setPromptText("e.g. Euro");

        //exchange rate
        Label rateLabel = new Label("Rate to USD:");
        rateField = new TextField();
        rateField.setPromptText("e.g. 1.08");

        //save button
        saveButton = new Button("Save Currency");

        //layout
        VBox layout = new VBox(10);

        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                title,
                abbreviationLabel,
                abbreviationField,
                nameLabel,
                nameField,
                rateLabel,
                rateField,
                saveButton
        );

        Scene scene = new Scene(layout, 350, 400);

        stage.setTitle("Add Currency");
        stage.setScene(scene);
    }

    public void showAndWait() {
        stage.showAndWait();
    }

    public void close() {
        stage.close();
    }

    public TextField getAbbreviationField() {
        return abbreviationField;
    }

    public TextField getNameField() {
        return nameField;
    }

    public TextField getRateField() {
        return rateField;
    }

    public Button getSaveButton() {
        return saveButton;
    }
}