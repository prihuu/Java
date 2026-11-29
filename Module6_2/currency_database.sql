
--drop the previous database
DROP DATABASE IF EXISTS currency_converter;

--create the database
CREATE DATABASE currency_converter;

USE currency_converter;

--create the currencies table
CREATE TABLE currencies (
                            abbreviation CHAR(3) PRIMARY KEY,
                            name VARCHAR(50) NOT NULL,
                            rateToUSD DECIMAL(18, 8) NOT NULL
);

--insert currency data
INSERT INTO currencies (abbreviation, name, rateToUSD)
VALUES
    ('USD', 'US Dollar', 1.00000000),
    ('EUR', 'Euro', 0.91265900),
    ('GBP', 'British Pound', 0.76210600),
    ('JPY', 'Japanese Yen', 159.54000000),
    ('CHF', 'Swiss Franc', 0.83572100),
    ('CAD', 'Canadian Dollar', 1.42450000),
    ('AUD', 'Australian Dollar', 1.49960000),
    ('SEK', 'Swedish Krona', 10.22350000);

--drop appuser if it already exists
DROP USER IF EXISTS 'appuser'@'localhost';

--create appuser
CREATE USER 'appuser'@'localhost'
IDENTIFIED BY 'princess';

--grant only the required privilege
GRANT SELECT ON currency_converter.currencies
    TO 'appuser'@'localhost';
