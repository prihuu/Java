package controller;

import dao.CurrencyDao;
import entity.Currency;
import view.CurrencyView;
import view.AddCurrencyView;

import javafx.scene.control.Alert;

import java.util.List;

public class CurrencyController {

    private CurrencyDao dao;
    private CurrencyView view;

    public CurrencyController(CurrencyView view) {

        this.dao = new CurrencyDao();
        this.view = view;

        refreshCurrencies();

        //handles convert button click
        view.getConvertButton().setOnAction(event -> convertCurrency());

        //handles add currency button click
        view.getAddCurrencyButton().setOnAction(
                event -> openAddCurrencyWindow()
        );
    }

    //loads currencies into the dropdown menus
    private void refreshCurrencies() {

        try {
            List<Currency> currencies = dao.getAllCurrencies();

            view.getFromCurrencyBox().getItems().clear();
            view.getToCurrencyBox().getItems().clear();

            view.getFromCurrencyBox().getItems().addAll(currencies);
            view.getToCurrencyBox().getItems().addAll(currencies);

            if (currencies.size() >= 2) {
                view.getFromCurrencyBox().setValue(currencies.get(0));
                view.getToCurrencyBox().setValue(currencies.get(1));
            }

        } catch (RuntimeException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Database Error");
            alert.setHeaderText("JPA Error");

            alert.setContentText(
                    e.getClass().getName() + "\n" + e.getMessage()
            );

            alert.showAndWait();
        }
    }

    //opens the window for adding a currency
    private void openAddCurrencyWindow() {

        AddCurrencyView addView = new AddCurrencyView();

        addView.getSaveButton().setOnAction(event -> {

            try {
                String abbreviation =
                        addView.getAbbreviationField().getText().trim().toUpperCase();

                String name =
                        addView.getNameField().getText().trim();

                double rate =
                        Double.parseDouble(addView.getRateField().getText());

                if (abbreviation.isEmpty() || name.isEmpty() || rate <= 0) {
                    showError("Please enter valid currency details.");
                    return;
                }

                Currency currency = new Currency(abbreviation, name, rate);

                dao.addCurrency(currency);

                addView.close();

            } catch (NumberFormatException e) {
                showError("Please enter a valid exchange rate.");

            } catch (RuntimeException e) {
                showDatabaseError(e);
            }
        });

        //waits until the new window is closed
        addView.showAndWait();

        //refreshes currencies after the window closes
        refreshCurrencies();
    }

    private void convertCurrency() {

        try {
            double amount = Double.parseDouble(
                    view.getAmountField().getText()
            );

            if (amount <= 0) {
                showError("Amount must be bigger than zero.");
                return;
            }

            Currency fromCurrency =
                    view.getFromCurrencyBox().getValue();

            Currency toCurrency =
                    view.getToCurrencyBox().getValue();

            if (fromCurrency == null || toCurrency == null) {
                showError("Please select both currencies.");
                return;
            }

            double fromRate =
                    dao.getExchangeRate(fromCurrency.getAbbreviation());

            double toRate =
                    dao.getExchangeRate(toCurrency.getAbbreviation());

            double amountInUSD = amount / fromRate;

            double convertedAmount = amountInUSD * toRate;

            view.getResultField().setText(
                    String.format("%.2f", convertedAmount)
            );

        } catch (NumberFormatException e) {
            showError("Please enter a valid number.");

        } catch (RuntimeException e) {
            showDatabaseError(e);
        }
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Input Error");
        alert.setHeaderText("Invalid Input");
        alert.setContentText(message);

        alert.showAndWait();
    }

    private void showDatabaseError(RuntimeException e) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Database Error");
        alert.setHeaderText("Database Operation Failed");

        String errorMessage = e.getClass().getSimpleName()
                + "\n" + e.getMessage();

        if (e.getCause() != null) {
            errorMessage += "\n\nCaused by:\n"
                    + e.getCause().getClass().getSimpleName()
                    + "\n" + e.getCause().getMessage();
        }

        alert.setContentText(errorMessage);
        alert.showAndWait();
    }
}