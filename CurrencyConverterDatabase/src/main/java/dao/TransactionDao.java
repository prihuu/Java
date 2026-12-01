package dao;

import datasource.JpaUtil;
import entity.Transaction;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class TransactionDao {

    //saves a currency exchange transaction
    public void saveTransaction(Transaction transaction) {

        EntityManager em = JpaUtil.getEntityManagerFactory()
                .createEntityManager();

        EntityTransaction dbTransaction = em.getTransaction();

        try {
            dbTransaction.begin();

            em.persist(transaction);

            dbTransaction.commit();

        } catch (RuntimeException e) {

            if (dbTransaction.isActive()) {
                dbTransaction.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }
}
