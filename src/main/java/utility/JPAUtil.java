package utility;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory(
                    "hotel-persistence-unit");

    public static EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }
}
