package gov.iti.jets.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.function.Function;

public class JpaUtil {

    private static volatile EntityManagerFactory EMF;

    public static EntityManagerFactory getInstance() {
        if (EMF == null) {
            synchronized (JpaUtil.class) {
                if (EMF == null) {
                    EMF = Persistence.createEntityManagerFactory("rest");
                }
            }
        }
        return EMF;
    }
    private JpaUtil() {}

    public static EntityManager getEntityManager() {
        return getInstance().createEntityManager();
    }
    public static <T> T executeInTransaction(Function<EntityManager, T> action) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            T result = action.apply(em);
            tx.commit();
            return result;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static <T> T execute(Function<EntityManager, T> action) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return action.apply(em);
        } finally {
            em.close();
        }
    }

    public static void close() {
        if (EMF != null && EMF.isOpen()) {
            EMF.close();
        }
    }
}
