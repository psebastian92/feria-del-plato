package com.app.config;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class StartupListener implements ServletContextListener {

    private static EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("🚀 Inicializando Hibernate al iniciar la app de la Feria del plato...");
        emf = Persistence.createEntityManagerFactory("feriaPU");
        sce.getServletContext().setAttribute("emf", emf);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("🛑 Cerrando EntityManagerFactory en app de la Feria del plato...");
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
