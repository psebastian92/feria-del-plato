package com.app.persistencia;

import java.util.List;
import com.app.logica.Producto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class ProductoJpaController {

    // Fábrica de conexiones a la base de datos
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("feriaPU");

    // Devuelve el EntityManager (objeto que maneja las operaciones con la BD)
    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // ===========================
    //          CREAR
    // ===========================
    public void crear(Producto producto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(producto);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ===========================
    //          EDITAR
    // ===========================
    public void editar(Producto producto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(producto);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ===========================
    //          ELIMINAR
    // ===========================
    public void destruir(int id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Producto producto = em.find(Producto.class, id);
            if (producto != null) {
                em.remove(producto);
            }
            em.getTransaction().commit();
            System.out.println("Producto eliminado con éxito!");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ===========================
    //          BUSCAR UNO
    // ===========================
    public Producto buscarUnoSolo(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Producto.class, id);
        } finally {
            em.close();
        }
    }

    // ===========================
    //          BUSCAR TODOS
    // ===========================
    public List<Producto> buscarTodos() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT p FROM Producto p";
            TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
