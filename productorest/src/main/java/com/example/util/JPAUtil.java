package com.example.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class JPAUtil {

    private static final EntityManagerFactory EMF = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
        Map<String,String> overrides = new HashMap<>();

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url !=null) overrides.put("javax.persistence.jdbc.url", url);
        if (user !=null) overrides.put("javax.persistence.jdbc.user", user);
        if (password !=null) overrides.put("javax.persistence.jdbc.password", password);

        return Persistence.createEntityManagerFactory("cuentaPU", overrides);
    }

    public static EntityManager getEntityManager(){
        return EMF.createEntityManager();
    }
}
