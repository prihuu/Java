
--retrieves all currencies
SELECT *
FROM currency_converter.currencies;

--retrieves the currency with abbreviation EUR
SELECT *
FROM currency_converter.currencies
WHERE abbreviation = 'EUR';

--counts the number of currencies
SELECT COUNT(*) AS number_of_currencies
FROM currency_converter.currencies;

--retrieves the currency with the highest exchange rate
SELECT *
FROM currency_converter.currencies
ORDER BY rateToUSD DESC
    LIMIT 1;
