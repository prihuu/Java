package controller;

import dao.CurrencyDao;
import entity.Currency;
import view.CurrencyView;
import javafx.scene.control.Alert;

import java.sql.SQLException;
import java.util.List;

public class CurrencyController {

    private CurrencyDao dao;
    private CurrencyView view;

    public CurrencyController(CurrencyView view) {

        this.dao = new CurrencyDao();
        this.view = view;

        try {
            //gets currencies from the database
            List<Currency> currencies = dao.getAllCurrencies();

            //adds currencies to dropdown menus
            view.getFromCurrencyBox().getItems().addAll(currencies);
            view.getToCurrencyBox().getItems().addAll(currencies);

            //sets default currencies
            if (currencies.size() >= 2) {
                view.getFromCurrencyBox().setValue(currencies.get(0));
                view.getToCurrencyBox().setValue(currencies.get(1));
            }

        } catch (SQLException e) {
            showDatabaseError();
        }

        //handles convert button click
        view.getConvertButton().setOnAction(event -> convertCurrency());
    }

    private void convertCurrency() {

        try {
            //gets amount entered by user
            double amount = Double.parseDouble(
                    view.getAmountField().getText()
            );

            if (amount <= 0) {
                showError("Amount must be bigger than zero.");
                return;
            }

            //gets selected currencies
            Currency fromCurrency =
                    view.getFromCurrencyBox().getValue();

            Currency toCurrency =
                    view.getToCurrencyBox().getValue();

            if (fromCurrency == null || toCurrency == null) {
                showError("Please select both currencies.");
                return;
            }

            //gets exchange rates from database
            double fromRate =
                    dao.getExchangeRate(fromCurrency.getAbbreviation());

            double toRate =
                    dao.getExchangeRate(toCurrency.getAbbreviation());

            //converts to USD, then to target currency
            double amountInUSD = amount / fromRate;

            double convertedAmount = amountInUSD * toRate;

            //shows result
            view.getResultField().setText(
                    String.format("%.2f", convertedAmount)
            );

        } catch (NumberFormatException e) {

            showError("Please enter a valid number.");

        } catch (SQLException e) {

            showDatabaseError();
        }
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Input Error");
        alert.setHeaderText("Invalid Input");
        alert.setContentText(message);

        alert.showAndWait();
    }

    private void showDatabaseError() {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Database Error");
        alert.setHeaderText("Database Connection Failed");
        alert.setContentText(
                "Could not connect to the currency database. " +
                        "Please check that MariaDB is running."
        );

        alert.showAndWait();
    }
}