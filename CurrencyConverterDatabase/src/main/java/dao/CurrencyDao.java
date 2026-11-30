package dao;

import datasource.MariaDbConnection;
import entity.Currency;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public List<Currency> getAllCurrencies() throws SQLException {

        List<Currency> currencies = new ArrayList<>();

        String sql = "SELECT abbreviation, name, rateToUSD FROM currencies";

        try (Connection connection = MariaDbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                String abbreviation = resultSet.getString("abbreviation");
                String name = resultSet.getString("name");
                double rate = resultSet.getDouble("rateToUSD");

                Currency currency = new Currency(abbreviation, name, rate);

                currencies.add(currency);
            }
        }

        return currencies;
    }

    public double getExchangeRate(String abbreviation) throws SQLException {

        String sql = "SELECT rateToUSD FROM currencies WHERE abbreviation = ?";

        try (Connection connection = MariaDbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, abbreviation);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getDouble("rateToUSD");
                } else {
                    throw new SQLException("Currency not found: " + abbreviation);
                }
            }
        }
    }
}
