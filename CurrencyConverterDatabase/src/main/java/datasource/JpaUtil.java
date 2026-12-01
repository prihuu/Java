package datasource;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {

    private static EntityManagerFactory entityManagerFactory;

    public static EntityManagerFactory getEntityManagerFactory() {

        if (entityManagerFactory == null) {

            System.out.println("Checking persistence.xml...");

            System.out.println(
                    JpaUtil.class.getClassLoader()
                            .getResource("META-INF/persistence.xml")
            );

            entityManagerFactory =
                    Persistence.createEntityManagerFactory("CurrencyPU");
        }

        return entityManagerFactory;
    }
}