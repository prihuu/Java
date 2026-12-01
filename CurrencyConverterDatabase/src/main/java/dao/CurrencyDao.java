package dao;

import datasource.JpaUtil;
import entity.Currency;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class CurrencyDao {

    //gets all currencies from the database
    public List<Currency> getAllCurrencies() {

        EntityManager em = JpaUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT c FROM Currency c", Currency.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    //gets the exchange rate of one currency
    public double getExchangeRate(String abbreviation) {

        EntityManager em = JpaUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            Currency currency = em.find(Currency.class, abbreviation);

            if (currency == null) {
                throw new IllegalArgumentException(
                        "Currency not found: " + abbreviation
                );
            }

            return currency.getRateToUSD();

        } finally {
            em.close();
        }
    }

    //adds a new currency to the database
    public void addCurrency(Currency currency) {

        EntityManager em = JpaUtil.getEntityManagerFactory()
                .createEntityManager();

        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            em.persist(currency);

            transaction.commit();

        } catch (RuntimeException e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }
}