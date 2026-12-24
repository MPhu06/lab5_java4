package com.poly.lab5.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * Shared JPA utility managing the PolyOE EntityManagerFactory.
 */
public final class JpaUtil {
    private static volatile EntityManagerFactory factory;

    private JpaUtil() {
    }

    public static EntityManager getEntityManager() {
        if (factory == null || !factory.isOpen()) {
            synchronized (JpaUtil.class) {
                if (factory == null || !factory.isOpen()) {
                    factory = Persistence.createEntityManagerFactory("PolyOE");
                }
            }
        }
        return factory.createEntityManager();
    }

    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}
